package petstoretests;

import org.json.JSONObject;
import org.testng.annotations.Test;

import com.api.PetAPIs;
import com.utils.BaseTest;

import io.restassured.response.Response;
import resources.dataproviders.PetstoreDataprovider;

public class PetstoreAPIChainTests extends BaseTest {

    private int dogID;

    @Test(dataProvider = "addPet", dataProviderClass = PetstoreDataprovider.class)
    public void addPet(String[] postPetPayload) {

        JSONObject jsonPOSTPetPayload = new JSONObject(postPetPayload[0]);
        String dogName = "Tintin";
        int categoryID = 1;
        int tagID = 12;
        String tagName = "Bowwow";
        String categoryName = "Dog";
        jsonPOSTPetPayload.put("id", 13);
        jsonPOSTPetPayload.put("name", dogName);
        jsonPOSTPetPayload.put("status", "available");
        jsonPOSTPetPayload.getJSONObject("category").put("id", categoryID);
        jsonPOSTPetPayload.getJSONObject("category").put("name", categoryName);
        jsonPOSTPetPayload.getJSONArray("tags").getJSONObject(0).put("id", tagID);
        jsonPOSTPetPayload.getJSONArray("tags").getJSONObject(0).put("name", tagName);
        
        PetAPIs petAPI = new PetAPIs();
        Response postResponse = petAPI.postPet(jsonPOSTPetPayload);
        validationLogger(postResponse.statusCode(), 200, "Validate POST pet was success");
        dogID = postResponse.jsonPath().getInt("id");

        validationLogger(dogID, 13, "Validate id");
        validationLogger(postResponse.jsonPath().get("name"), dogName, "Validate name");
        validationLogger(postResponse.jsonPath().getInt("category.id"), categoryID, "Validate category id");
        validationLogger(postResponse.jsonPath().get("category.name"), categoryName, "Validate category is Dog");
        validationLogger(postResponse.jsonPath().getInt("tags[0].id"), tagID, "Validate tag id");
        validationLogger(postResponse.jsonPath().get("tags[0].name"), tagName, "Validate tag name");
    }

    @Test(dependsOnMethods = "addPet")
    public void getPetById() {
        PetAPIs petAPI = new PetAPIs();
        Response getResponse = petAPI.getPetById(dogID);
        validationLogger(getResponse.statusCode(), 200, "Validate GET pet was success");

        validationLogger(getResponse.jsonPath().getInt("id"), dogID, "Validate id");
        validationLogger(getResponse.jsonPath().get("name"), "Tintin", "Validate name");
        validationLogger(getResponse.jsonPath().getInt("category.id"), 1, "Validate category id");
        validationLogger(getResponse.jsonPath().get("category.name"), "Dog", "Validate category is Dog");
        validationLogger(getResponse.jsonPath().getInt("tags[0].id"), 12, "Validate tag id");
        validationLogger(getResponse.jsonPath().get("tags[0].name"), "Bowwow", "Validate tag name");
    }

    @Test(dependsOnMethods = "getPetById", dataProvider = "updatePet", dataProviderClass = PetstoreDataprovider.class)
    public void updatePet(String[] updatePetPayload) {

        JSONObject jsonPUTPetPayload = new JSONObject(updatePetPayload[0]);
        String dogName = "Senior Tintin";
        int categoryID = 1;
        int tagID = 12;
        String tagName = "Woof";
        String categoryName = "Dog";
        jsonPUTPetPayload.put("id", dogID);
        jsonPUTPetPayload.put("name", dogName);
        jsonPUTPetPayload.getJSONObject("category").put("id", categoryID);
        jsonPUTPetPayload.getJSONObject("category").put("name", categoryName);
        jsonPUTPetPayload.getJSONArray("tags").getJSONObject(0).put("id", tagID);
        jsonPUTPetPayload.getJSONArray("tags").getJSONObject(0).put("name", tagName);
        
        PetAPIs petAPI = new PetAPIs();
        Response postResponse = petAPI.updatePet(jsonPUTPetPayload);
        validationLogger(postResponse.statusCode(), 200, "Validate POST pet was success");
        dogID = postResponse.jsonPath().getInt("id");

        validationLogger(dogID, 13, "Validate id");
        validationLogger(postResponse.jsonPath().get("name"), dogName, "Validate updated name");
        validationLogger(postResponse.jsonPath().getInt("category.id"), categoryID, "Validate category id");
        validationLogger(postResponse.jsonPath().get("category.name"), categoryName, "Validate category is Dog");
        validationLogger(postResponse.jsonPath().getInt("tags[0].id"), tagID, "Validate tag id");
        validationLogger(postResponse.jsonPath().get("tags[0].name"), tagName, "Validate updated tag name");
        validationLogger(postResponse.jsonPath().get("status"), "available", "Validate status");
    }

    @Test(dependsOnMethods = "updatePet")
    public void deletePetById() {
        PetAPIs petAPI = new PetAPIs();
        Response deleteResponse = petAPI.deletePetById(dogID);
        validationLogger(deleteResponse.statusCode(), 200, "Validate DELETE pet was success");

        validationLogger(deleteResponse.jsonPath().getInt("code"), 200, "Validate code");
        validationLogger(deleteResponse.jsonPath().get("type"), "unknown", "Validate name");
        validationLogger(deleteResponse.jsonPath().getInt("message"), dogID, "Validate category id");
    }

}
