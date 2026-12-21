package org.solidprinciples;
//Liskov Substitution principle
public abstract class CloudStorage {

    abstract void uploadFile(String fileName);

    abstract void downloadFile(String fileName);
}

class AWSStorage extends CloudStorage {

    @Override
    void uploadFile(String fileName) {
        System.out.println("Uploading " + fileName + " to AWS S3");
    }

    @Override
    void downloadFile(String fileName) {
        System.out.println("Downloading " + fileName + " from AWS S3");
    }
}

class AzureStorage extends CloudStorage {

    @Override
    void uploadFile(String fileName) {
        System.out.println("Uploading " + fileName + " to Azure Blob Storage");
    }

    @Override
    void downloadFile(String fileName) {
        System.out.println("Downloading " + fileName + " from Azure Blob Storage");
    }
}