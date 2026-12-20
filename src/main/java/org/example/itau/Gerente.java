package org.example.itau;

public class Gerente extends Dev { // Gera uma extensão da classe Dev, pode usar métodos e atributos dele.
    private String password;
    private String login;
    private double comission;

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(final String login) {
        this.login = login;
    }

    public double getComission() {
        return comission;
    }

    public void setComission(double comission) {
        this.comission = comission;
    }


}
