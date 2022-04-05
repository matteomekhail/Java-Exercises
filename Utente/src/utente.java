public class utente 
{
    private String username;
    private String password;

    public utente(String username, String password)
    {
        this.username=username;
        this.password=password;
    }

    public utente()
    {
        this.username="";
        this.password="";
    }

    public boolean equals(utente u)
    {
        if(this.username.equals(u.username) && this.password.equals(u.password))
            return true;
        else
            return false;
    }

    public void setUsername(String username)
    {
        this.username=username;
    }

    public void setPassword(String pw)
    {
        this.password=pw;
    }

    public void getUsername()
    {
        System.out.println(this.username);
    }

    public void getPassword()
    {
        System.out.println(this.password);
    }

    public void getUserInfo()
    {
        this.getUsername();
        this.getPassword();
    }

    public void changePassword(String user, String oldPassword, String newPassword)
    {
        if(this.username.equals(user) && this.password.equals(oldPassword))
            this.password=newPassword;
        else
            System.out.println("Username o Password non corrette");
    }
}