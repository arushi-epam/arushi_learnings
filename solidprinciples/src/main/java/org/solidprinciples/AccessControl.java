package org.solidprinciples;

// Interface Segregation Principle (ISP)

public class AccessControl {
    // Groups the access-control example in one class.
}

// Separate interfaces for different permissions

interface ReadAccess {
    void read();
}

interface WriteAccess {
    void write();
}

interface DeleteAccess {
    void delete();
}

// Developer requires read and write permissions
class Developer implements ReadAccess, WriteAccess {

    public void read() {
        System.out.println("Developer reading source code");
    }

    public void write() {
        System.out.println("Developer modifying source code");
    }
}

// Auditor requires only read permission
class Auditor implements ReadAccess {

    public void read() {
        System.out.println("Auditor viewing audit logs");
    }
}

// Administrator requires all permissions
class Administrator implements ReadAccess, WriteAccess, DeleteAccess {

    public void read() {
        System.out.println("Administrator reading records");
    }

    public void write() {
        System.out.println("Administrator updating records");
    }

    public void delete() {
        System.out.println("Administrator deleting records");
    }
}