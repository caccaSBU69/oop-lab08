package it.unibo.deathnote.imp;

import it.unibo.deathnote.api.DeathNote;
import java.util.Map;
import java.util.Objects;
import java.util.HashMap;

/**
 * Implementation of DeathNote.
 */
public final class ImpDeathNote implements DeathNote {

    private static final long CAUSE_TIME_LIMIT = 40;
    private static final long DETAILS_TIME_LIMIT = 6400;

    private final Map<String, Human> book;
    private String lastname;

    /**
     * Oppure non va niente.
     */
    public ImpDeathNote() {
        book = new HashMap<>();
    }

    @Override
    public String getRule(final int ruleNumber) {
        if (ruleNumber < 1 || ruleNumber > book.size()) {
            throw new IllegalArgumentException("The rule should beetween 1 and the number of rule");
        }
        return RULES.get(ruleNumber);
    }

    @Override
    public void writeName(final String name) {
        Objects.requireNonNull(name);
        book.put(name, new Human());
        this.lastname = name;
        book.get(name).setCause("Heart attack");
        book.get(name).setDetails("");
    }

    @Override
    public boolean writeDeathCause(final String cause) {
        if (!isNameWritten(lastname) || cause == null) {
            throw new IllegalStateException();
        }
        if (System.currentTimeMillis() - book.get(lastname).getDeathTime() < CAUSE_TIME_LIMIT) {
            book.get(lastname).setCause(cause);
        }
        return System.currentTimeMillis() - book.get(lastname).getDeathTime() < CAUSE_TIME_LIMIT;
    }

    @Override
    public boolean writeDetails(final String details) {
        if (!isNameWritten(lastname) && details != null) {
            throw new IllegalStateException();
        }
        if (System.currentTimeMillis() - book.get(lastname).getDeathTime() < DETAILS_TIME_LIMIT) {
            book.get(lastname).setDetails(details);
        }
        return System.currentTimeMillis() - book.get(lastname).getDeathTime() < DETAILS_TIME_LIMIT;
    }

    @Override
    public String getDeathCause(final String name) {
        if (!isNameWritten(lastname)) {
            throw new IllegalStateException();
        }
        return book.get(name).getCause();
    }

    @Override
    public String getDeathDetails(final String name) {
        if (!isNameWritten(lastname)) {
            throw new IllegalStateException();
        }
        return book.get(name).getDetails();
    }

    @Override
    public boolean isNameWritten(final String name) {
        return book.containsKey(name);
    }

    private final class Human {
        private String cause;
        private String details;
        private final long deathTime;

        Human() {
            deathTime = System.currentTimeMillis();
        }

        String getCause() {
            return this.cause;
        }

        String getDetails() {
            return this.details;
        }

        long getDeathTime() {
            return this.deathTime;
        }

        /**
         * Provides the cause of death of the person.
         *
         * @param cause the cause of death to return.
         */
        void setCause(final String cause) {
            this.cause = cause;
        }

        /**
         * Provides the details of death of the person.
         *
         * @param details the details of death to return.
         */
        void setDetails(final String details) {
            this.details = details;
        }
    }
}
