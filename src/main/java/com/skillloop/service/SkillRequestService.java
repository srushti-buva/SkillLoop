package com.skillloop.service;

import java.util.List;

import com.skillloop.dao.SkillCreditDAO;
import com.skillloop.dao.SkillRequestDAO;
import com.skillloop.dao.UserSkillDAO;
import com.skillloop.pojo.SkillRequest;
import com.skillloop.util.Transaction;
import com.skillloop.util.ValidationException;
import com.skillloop.util.ValidationUtil;

/** Skill exchange requests. */
public class SkillRequestService {
    private static final int EXCHANGE_COST = 10;
    private static final Object CREDIT_LOCK = new Object();
    private final SkillRequestDAO requestDAO = new SkillRequestDAO();
    private final UserSkillDAO userSkillDAO = new UserSkillDAO();
    private final SkillCreditDAO creditDAO = new SkillCreditDAO();
    private final NotificationService notifications = new NotificationService();

    public void send(int senderId, int receiverId, int skillId, String message) {
        if (senderId == receiverId) {
            throw new ValidationException("You cannot send a request to yourself.");
        }
        boolean offered = userSkillDAO.findByUser(receiverId).stream()
                .anyMatch(s -> s.getSkillId() == skillId && "OFFER".equals(s.getSkillType()));
        if (!offered) {
            throw new ValidationException("This user does not offer that skill.");
        }
        boolean pending = list(senderId).stream().anyMatch(r -> r.getSenderId() == senderId
                && r.getReceiverId() == receiverId && r.getSkillId() == skillId && "PENDING".equals(r.getStatus()));
        if (pending) {
            throw new ValidationException("A request is already pending.");
        }
        if (creditDAO.balance(senderId) < EXCHANGE_COST) {
            throw new ValidationException("You need " + EXCHANGE_COST + " skill credits.");
        }
        SkillRequest request = new SkillRequest();
        request.setSenderId(senderId);
        request.setReceiverId(receiverId);
        request.setSkillId(skillId);
        request.setMessage(ValidationUtil.required(message, "Message", 500));
        requestDAO.create(request);
        notifications.notify(receiverId, "New skill request", "You received a skill request.", "/requests");
    }

    /** Accepting moves credits from sender to receiver in one transaction. */
    public void respond(int requestId, int receiverId, boolean accept) {
        SkillRequest request = requestDAO.findById(requestId);
        if (request == null || request.getReceiverId() != receiverId) {
            throw new ValidationException("Request not found.");
        }
        String status = accept ? "ACCEPTED" : "REJECTED";
        synchronized (CREDIT_LOCK) { // stops two accepts spending the same credits
            if (accept && creditDAO.balance(request.getSenderId()) < EXCHANGE_COST) {
                throw new ValidationException("The sender does not have enough credits.");
            }
            Transaction.run(con -> {
                if (!requestDAO.respond(con, requestId, receiverId, status)) {
                    throw new ValidationException("This request was already answered.");
                }
                if (accept) {
                    creditDAO.add(con, request.getSenderId(), EXCHANGE_COST, "SPEND", "Skill: " + request.getSkillName());
                    creditDAO.add(con, receiverId, EXCHANGE_COST, "EARN", "Skill: " + request.getSkillName());
                }
            });
        }
        notifications.notify(request.getSenderId(), "Request " + status.toLowerCase(),
                "Your request for " + request.getSkillName() + " was " + status.toLowerCase() + ".", "/requests");
    }

    public List<SkillRequest> list(int userId) {
        return requestDAO.findByUser(userId);
    }
}
