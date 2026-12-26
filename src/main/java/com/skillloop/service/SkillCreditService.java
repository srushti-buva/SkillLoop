package com.skillloop.service;

import java.util.List;

import com.skillloop.dao.SkillCreditDAO;
import com.skillloop.pojo.SkillCredit;
import com.skillloop.util.PageUtil;

/** Skill credit balance and history. */
public class SkillCreditService {
    private final SkillCreditDAO creditDAO = new SkillCreditDAO();

    public int balance(int userId) {
        return creditDAO.balance(userId);
    }

    public List<SkillCredit> history(int userId, int page) {
        return creditDAO.findByUser(userId, PageUtil.PAGE_SIZE, PageUtil.offset(page));
    }

    public int count(int userId) {
        return creditDAO.countByUser(userId);
    }
}
