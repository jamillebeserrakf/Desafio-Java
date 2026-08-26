public class Desafio02JamilleBeserra {
    public static void main(String[] args){

    String texto = "  Java é muito Legal!  ";
    texto = texto.trim();
    System.out.println(texto.endsWith("Legal!"));
    System.out.println(texto.toUpperCase().endsWith("LEGAL!"));
    texto = texto.replace ("Legal", "Incrível");
    System.out.println(texto);
    String [] palavras = texto.split(" ");
    for (String palavra : palavras){
        System.out.println(palavra);
        


    }
}

}