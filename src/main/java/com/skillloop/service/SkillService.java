package com.skillloop.service;

import java.util.List;

import com.skillloop.dao.SkillDAO;
import com.skillloop.dao.UserSkillDAO;
import com.skillloop.pojo.Skill;
import com.skillloop.pojo.UserSkill;
import com.skillloop.util.PageUtil;
import com.skillloop.util.ValidationException;
import com.skillloop.util.ValidationUtil;

/** Skill catalog and user skills. */
public class SkillService {
    private final SkillDAO skillDAO = new SkillDAO();
    private final UserSkillDAO userSkillDAO = new UserSkillDAO();

    public List<Skill> all() {
        return skillDAO.findAll();
    }

    public List<Skill> search(String keyword, String category, int page) {
        return skillDAO.search(clean(keyword), clean(category), PageUtil.PAGE_SIZE, PageUtil.offset(page));
    }

    public int count(String keyword, String category) {
        return skillDAO.countSearch(clean(keyword), clean(category));
    }

    public List<UserSkill> mySkills(int userId) {
        return userSkillDAO.findByUser(userId);
    }

    public void addToUser(int userId, int skillId, String type, String proficiency) {
        if (!"OFFER".equals(type) && !"WANT".equals(type)) {
            throw new ValidationException("Choose offer or want.");
        }
        checkLevel(proficiency);
        if (skillDAO.findById(skillId) == null) {
            throw new ValidationException("Skill not found.");
        }
        if (mySkills(userId).stream().anyMatch(s -> s.getSkillId() == skillId && s.getSkillType().equals(type))) {
            throw new ValidationException("You already added this skill.");
        }
        UserSkill us = new UserSkill();
        us.setUserId(userId);
        us.setSkillId(skillId);
        us.setSkillType(type);
        us.setProficiency(proficiency);
        userSkillDAO.create(us);
    }

    public void updateLevel(int id, int userId, String proficiency) {
        checkLevel(proficiency);
        userSkillDAO.updateProficiency(id, userId, proficiency);
    }

    public void removeFromUser(int id, int userId) {
        userSkillDAO.delete(id, userId);
    }

    /** Admin: id 0 creates a new skill. */
    public void save(Skill skill) {
        skill.setName(ValidationUtil.required(skill.getName(), "Skill name", 100));
        skill.setCategory(ValidationUtil.required(skill.getCategory(), "Category", 100));
        if (all().stream().anyMatch(s -> s.getId() != skill.getId() && s.getName().equalsIgnoreCase(skill.getName()))) {
            throw new ValidationException("This skill already exists.");
        }
        if (skill.getId() == 0) {
            skillDAO.create(skill);
        } else {
            skillDAO.update(skill);
        }
    }

    public void delete(int id) {
        skillDAO.delete(id);
    }

    private void checkLevel(String level) {
        if (level == null || !level.matches("BEGINNER|INTERMEDIATE|ADVANCED")) {
            throw new ValidationException("Choose a proficiency level.");
        }
    }

    private String clean(String value) {
        return value == null ? "" : value.trim();
    }
}
