package de.thws.L15;

public abstract class QuizFrage {

        protected String frage;

        public QuizFrage(String frage) {

            this.frage = frage;
        }

        public abstract String formatieren();
    }


