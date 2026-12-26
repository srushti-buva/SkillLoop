package com.skillloop.service;

import java.util.List;

import com.skillloop.dao.UserSkillDAO;
import com.skillloop.pojo.UserSkill;

/** Matches wanted skills with people who offer them. */
public class RecommendationService {
    private final UserSkillDAO userSkillDAO = new UserSkillDAO();

    public List<UserSkill> forUser(int userId) {
        return userSkillDAO.recommend(userId);
    }
}
