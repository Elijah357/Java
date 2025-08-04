package org.example;

import java.sql.Timestamp;

public class Record {
        private int recordId;
        private int bookId;
        private String title;
        private String author;
        private int productionYear;
        private String fullName;
        private Timestamp issueDate;


        public Record(int recordId, int bookId, String title, String author, int productionYear, String fullName, Timestamp issueDate) {
            this.recordId = recordId;
            this.bookId = bookId;
            this.title = title;
            this.author = author;
            this.productionYear = productionYear;
            this.fullName = fullName;
            this.issueDate = issueDate;
        }

        public int getRecordId(){
            return recordId;
        }

        public int getBookId() {
            return bookId;
        }

        public String getTitle() {
            return title;
        }

        public String getAuthor() {
            return author;
        }

        public int getProductionYear() {
            return productionYear;
        }

        public String getFullName() {
            return fullName;
        }

        public Timestamp getIssueDate() {
            return issueDate;
        }
    }




