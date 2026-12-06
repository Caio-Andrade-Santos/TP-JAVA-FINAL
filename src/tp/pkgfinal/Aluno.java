/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp.pkgfinal;

/**
 *
 * @author cavia
 */
public class Aluno {

    private String nome;
    private int idade;
    private float peso;
    private float altura;
    private String objetivo;

    public void setNome(String n) {
        if (n == null || n.trim().isEmpty()) {
            throw new IllegalArgumentException("O nome não pode ser vazio.");
        }

        nome = n;
    }

    public void setIdade(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("A idade não é valida ser vazio.");
        }

        idade = i;
    }

    public void setPeso(float p) {
        if (p <= 0) {
            throw new IllegalArgumentException("O peso deve ser maior que zero.");
        }

        peso = p;
    }

    public void setAltura(float a) {
        if (a <= 0) {
            throw new IllegalArgumentException("A altura deve ser maior que zero.");
        }

        altura = a;
    }

    public void setObjetivo(String o) {
        if (o == null || o.trim().isEmpty()) {
            throw new IllegalArgumentException("O objetivo não pode ser vazio.");
        }

        objetivo = o;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public float getPeso() {
        return peso;
    }

    public float getAltura() {
        return altura;
    }

    public String getObjetivo() {
        return objetivo;
    }

    public Aluno(String n, int i, float p, float a, String ob) {
        setNome(n);
        setIdade(i);
        setPeso(p);
        setAltura(a);
        setObjetivo(ob);
    }
    
   public String toJson() {
        return "{\n"
                + "  \"nome\": \"" + escapeJson(nome) + "\",\n"
                + "  \"idade\": " + idade + ",\n"
                + "  \"peso\": " + peso + ",\n"
                + "  \"altura\": " + altura + ",\n"
                + "  \"objetivo\": \"" + escapeJson(objetivo) + "\"\n"
                + "}";
    }

    private String escapeJson(String valor) {
        if (valor == null) {
            return "";
        }
        return valor
                .replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r")
                .replace("\t", "\\t");
    }
}
