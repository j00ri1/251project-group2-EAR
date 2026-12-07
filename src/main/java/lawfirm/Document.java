package lawfirm;

import java.time.LocalDate;


public class Document {

    private int documentID;
    private String documentName;
    private String documentType;
    private LocalDate uploadDate;

   
    private Case legalCase;

    public Document(int documentID, String documentName, String documentType,
                    LocalDate uploadDate, Case legalCase) {
        this.documentID = documentID;
        this.documentName = documentName;
        this.documentType = documentType;
        this.uploadDate = uploadDate;
        this.legalCase = legalCase;
    }

    // getters 
    public int getDocumentID() { return documentID; }
    public String getDocumentName() { return documentName; }
    public String getDocumentType() { return documentType; }
    public LocalDate getUploadDate() { return uploadDate; }
    public Case getCase() { return legalCase; }

    @Override
    public String toString() {
        return "Document{id=" + documentID + ", name=" + documentName + ", type=" + documentType
                + ", uploaded=" + uploadDate + ", caseID=" + legalCase.getCaseID() + "}";
    }
}
