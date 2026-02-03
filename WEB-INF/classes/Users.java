public class Users{
	public String name, email, phone;
	
	public Users(String n, String e, String p){
		name = n;
		email = e;
		phone = p;
	}
	
	public String toString(){
		return "\t"+name+"\t"+email+"\t"+phone+"\n";
	}
}