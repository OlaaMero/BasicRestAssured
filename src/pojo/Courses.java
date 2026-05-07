package pojo;
import java.util.List;

public class Courses {
	
private List<WebAutomation> webAutomation; //webAuotmation is array becuase of [], therefore we have to tell taht we are getting the list of indexes - we dont know hom many at teh end
private List<Api> api;
private List<Mobile> mobile;

public List<Api> getApi() {
	return api;
}
public void setApi(List<Api> api) {
	this.api = api;
}
public List<Mobile> getMobile() {
	return mobile;
}
public void setMobile(List<Mobile> mobile) {
	this.mobile = mobile;
}
public List<WebAutomation> getWebAutomation() {
	return webAutomation;
}
public void setWebAutomation(List<WebAutomation> webAutomation) {
	this.webAutomation = webAutomation;
}
}

