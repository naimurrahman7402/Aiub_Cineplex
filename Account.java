import java.lang.*;
import java.util.*;
import java.io.*;

public class Account
{
	private String username;
	private String userpass;
	private String confirmPassword;
	private String email;
	private Scanner sc;
	
	private File file; 
	private FileWriter filewriter;
	
	public Account()
	{
		this.username="";
	}
	
	public Account(String username,String userpass,String confirmPassword,String email)
	{
		this.username=username;
		this.userpass=userpass;
		this.confirmPassword = confirmPassword;
		this.email = email;
	}
	
	
	public void setuname(String username)
	{
		this.username = username;
	}
	
	
	public void setupass(String userpass)
	{
		this.userpass = userpass;
	}
	
	
	public void setconfirmPassword(String confirmPassword)
	{
		this.confirmPassword=confirmPassword;
	}
	
	
	public void setemail(String email)
	{
		this.email = email;
	}
	
	
	
	public String getusername()
	{
		return username;
	}
	
	
	public String getuserpass()
	{
		return userpass;
	}
	
	
	public String getconfirmPassword()
	{
		return confirmPassword;
	}
	
	
	public String getemail()
	{
		return email;
	}
	
	
	
	public void addaccount()
	{
		try
		{
		file=new File("./data.txt");
		file.createNewFile();
		
		filewriter = new FileWriter(file,true);
		
		filewriter.write(getusername()+"\t");
		filewriter.write(getuserpass()+"\n");
		filewriter.write(getconfirmPassword()+"\n");
		filewriter.write(getemail()+"\n");
		
		filewriter.flush();
		filewriter.close();
		}
		catch(IOException ioe)
		{
			ioe.printStackTrace();
		}
		
		
	}
	
	
	public boolean getAccount( String username,String userpass){
		boolean flag = true;
		
		try{
		
		file = new File ("./data.text");
		sc = new Scanner(file);
		
		while(sc.hasNextLine())
		{
			String line = sc.nextLine();
			String[] value = line.split("\t");
			if(value[0].equals(username)&&value[1].equals(userpass))
			{
				
				flag = false;
				
			}
			
		}
		}
		
		catch(IOException ioe){
			
			ioe.printStackTrace();
		}
		
		return flag;
		
		
	}
}