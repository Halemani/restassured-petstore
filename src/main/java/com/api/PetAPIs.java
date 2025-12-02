package com.api;

import org.json.JSONObject;

import com.aventstack.extentreports.markuputils.CodeLanguage;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.utils.BaseTest;
import com.utils.PetStoreConstants;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class PetAPIs extends BaseTest {

    public Response postPet(JSONObject postPayload) {

        RequestSpecification postSpec = RestAssured.given();
        postSpec.baseUri(PetStoreConstants.BASE_URL);
        postSpec.basePath(PetStoreConstants.PET_ENDPOINT);

        getReporter().info("POST Pet Request URL: " + PetStoreConstants.BASE_URL + PetStoreConstants.PET_ENDPOINT);
        getReporter().info(MarkupHelper.createCodeBlock(postPayload.toString(), CodeLanguage.JSON));

        Response postResponse = postSpec
                .contentType("application/json")
                .body(postPayload.toString())
                .when()
                .log().all()
                .post()
                .then()
                .log().all()
                .extract()
                .response();

        getReporter().info("POST Pet Response: " + postResponse.getStatusCode());
        getReporter().info(MarkupHelper.createCodeBlock(postResponse.asString(), CodeLanguage.JSON));

        return postResponse;

    }

    public Response getPetById(int Id) {

        RequestSpecification getSpec = RestAssured.given();
        getSpec.baseUri(PetStoreConstants.BASE_URL);
        getSpec.basePath(PetStoreConstants.PET_ENDPOINT);

        getReporter().info("GET Pet Request URL: " + PetStoreConstants.BASE_URL + PetStoreConstants.PET_ENDPOINT + "/" + Id);

        Response getResponse = getSpec
                .contentType("application/json")
                .when()
                .log().all()
                .get(String.valueOf(Id))
                .then()
                .log().all()
                .extract()
                .response();

        getReporter().info("GET Pet Response: " + getResponse.getStatusCode());
        getReporter().info(MarkupHelper.createCodeBlock(getResponse.asString(), CodeLanguage.JSON));

        return getResponse;

    }

    public Response updatePet(JSONObject putPayload) {

        RequestSpecification putSpec = RestAssured.given();
        putSpec.baseUri(PetStoreConstants.BASE_URL);
        putSpec.basePath(PetStoreConstants.PET_ENDPOINT);

        getReporter().info("PUT Pet Request URL: " + PetStoreConstants.BASE_URL + PetStoreConstants.PET_ENDPOINT);
        getReporter().info(MarkupHelper.createCodeBlock(putPayload.toString(), CodeLanguage.JSON));

        Response putResponse = putSpec
                .contentType("application/json")
                .body(putPayload.toString())
                .when()
                .log().all()
                .put()
                .then()
                .log().all()
                .extract()
                .response();

        getReporter().info("PUT Pet Response: " + putResponse.getStatusCode());
        getReporter().info(MarkupHelper.createCodeBlock(putResponse.asString(), CodeLanguage.JSON));

        return putResponse;

    }

    public Response deletePetById(int Id) {

        RequestSpecification deleteSpec = RestAssured.given();
        deleteSpec.baseUri(PetStoreConstants.BASE_URL);
        deleteSpec.basePath(PetStoreConstants.PET_ENDPOINT);

        getReporter().info("DELETE Pet Request URL: " + PetStoreConstants.BASE_URL + PetStoreConstants.PET_ENDPOINT + "/" + Id);

        Response deleteResponse = deleteSpec
                .contentType("application/json")
                .when()
                .log().all()
                .delete(String.valueOf(Id))
                .then()
                .log().all()
                .extract()
                .response();

        getReporter().info("DELETE Pet Response: " + deleteResponse.getStatusCode());
        getReporter().info(MarkupHelper.createCodeBlock(deleteResponse.asString(), CodeLanguage.JSON));

        return deleteResponse;

    }

}
