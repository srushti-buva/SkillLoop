package com.skillloop.util;

import java.sql.Connection;
import java.sql.SQLException;

/** Runs several statements as one commit or rollback. */
public final class Transaction {
    public interface Work<T> {
        T apply(Connection con) throws SQLException;
    }

    public interface Action {
        void apply(Connection con) throws SQLException;
    }

    private Transaction() {
    }

    public static <T> T call(Work<T> work) {
        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false);
            try {
                T result = work.apply(con);
                con.commit();
                return result;
            } catch (SQLException | RuntimeException e) {
                con.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new DataAccessException("Transaction failed", e);
        }
    }

    public static void run(Action action) {
        call(con -> {
            action.apply(con);
            return null;
        });
    }
}
