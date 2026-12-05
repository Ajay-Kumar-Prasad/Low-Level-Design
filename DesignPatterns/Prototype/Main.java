import java.util.Arrays;

public class Main {

    public static void main(String[] args) {

        // STEP 1: Create original prototype

        Formatting formatting = new Formatting(
                "Arial",
                12,
                "A4"
        );

        Document technicalReport = new Document(
                "Technical Report",
                formatting,
                Arrays.asList(
                        "Introduction",
                        "Conclusion"
                )
        );


        // STEP 2: Create Prototype Registry

        DocumentRegistry registry = new DocumentRegistry();

        registry.register("TECHNICAL", technicalReport);


        // STEP 3: Retrieve a clone from registry

        Document researchPaper = registry.get("TECHNICAL");


        // STEP 4: Customize the cloned document

        researchPaper.setTitle("Research Paper");

        researchPaper.addSection("Methodology");
        researchPaper.addSection("Results");


        // STEP 5: Create another clone

        Document businessProposal = registry.get("TECHNICAL");

        businessProposal.setTitle("Business Proposal");

        businessProposal.addSection("Financial Analysis");


        // STEP 6: Display all documents

        System.out.println("\nORIGINAL DOCUMENT");

        technicalReport.display();


        System.out.println("\nCLONED DOCUMENT 1");

        researchPaper.display();


        System.out.println("\nCLONED DOCUMENT 2");

        businessProposal.display();
    }
}