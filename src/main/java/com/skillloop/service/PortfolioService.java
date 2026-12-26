package com.skillloop.service;

import java.util.LinkedHashMap;
import java.util.Map;


/** Collects portfolio page data. */
public class PortfolioService {
    private final UserService users = new UserService();
    private final SkillService skills = new SkillService();
    private final ProjectService projects = new ProjectService();
    private final ReviewService reviews = new ReviewService();

    public Map<String, Object> portfolio(int userId) {
        Map<String, Object> data = new LinkedHashMap<>();
        data.put("user", users.get(userId));
        data.put("skills", skills.mySkills(userId));
        data.put("projects", projects.mine(userId));
        data.put("reviews", reviews.received(userId));
        data.put("averageRating", reviews.average(userId));
        return data;
    }
}
