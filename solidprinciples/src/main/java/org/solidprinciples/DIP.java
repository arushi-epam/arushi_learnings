package org.solidprinciples;

// Dependency Inversion Principle

interface Database {
    void save();
}

class MySQLDatabase implements Database {

    public void save() {
        System.out.println("Saving to MySQL");
    }
}

class PostgreSQLDatabase implements Database {

    public void save() {
        System.out.println("Saving to PostgreSQL");
    }
}
class MongoDBDatabase implements Database {

    @Override
    public void save() {
        System.out.println("Saving data to MongoDB");
    }
}

class DIP {

    private final Database db;

    DIP(Database db) {
        this.db = db;
    }

    void saveUser() {
        db.save();
    }
}