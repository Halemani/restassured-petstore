package resources.dataproviders;

import java.nio.file.Files;
import java.nio.file.Paths;

import org.testng.annotations.DataProvider;

public class PetstoreDataprovider {

    @DataProvider(name = "addPet")
    public Object[][] addPet() throws Exception {
        String postJsonFilePath = "src/test/java/resources/testdata/post.json";
        String postJson = new String(Files.readAllBytes(Paths.get(postJsonFilePath)));

        return new Object[][]{{postJson}};
    }

    @DataProvider(name = "updatePet")
    public Object[][] updatePet() throws Exception {
        String putJsonFilePath = "src/test/java/resources/testdata/put.json";
        String putJson = new String(Files.readAllBytes(Paths.get(putJsonFilePath)));

        return new Object[][]{{putJson}};
    }

}
