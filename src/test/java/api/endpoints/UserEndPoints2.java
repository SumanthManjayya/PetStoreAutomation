package api.endpoints;

import static io.restassured.RestAssured.given;

import java.util.ResourceBundle;

import api.payload.User;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class UserEndPoints2 {
	
static 	ResourceBundle geturl(){
		
		
		    ResourceBundle bundle = ResourceBundle.getBundle("routes");
		    return bundle;
		   
		
		
	}
	

	public static  Response CreateUser(User Payload){
	
		String post_url = geturl().getString("post_url");
		
		
	Response res=given()
	.contentType(ContentType.JSON)
	.accept(ContentType.JSON)
	.body(Payload)
	.when()
	.post(post_url);
	
	
	
	
	
	return res;
	
	
	
}


public static  Response ReadUser(String UserName){
	
	
	String get_url = geturl().getString("get_url");
	
	Response res=given()
			.pathParam("username", UserName)
	
	.when()
	.get(get_url);
	
	
	
	
	
	return res;
	
	
	
}

public static Response UpdateUser(String UserName, User Payload) {
	
	String update_url = geturl().getString("update_url");
	
	
Response res = given()
    .contentType(ContentType.JSON)
    .accept(ContentType.JSON)
    .pathParam("username", UserName)
    .body(Payload)
    .when()
    .put(update_url);

return res;
}



public static  Response DeleteUser(String UserName){

	String Delete_url = geturl().getString("Delete_url");
	
Response res=given()
		.pathParam("username", UserName)

.when()
.delete(Delete_url);





return res;



}




}


