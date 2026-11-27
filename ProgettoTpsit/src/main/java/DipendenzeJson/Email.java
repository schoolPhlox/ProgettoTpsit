/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DipendenzeJson;

/**
 *
 * @author arieladolfpaolo.deso
 */
public class Email {
    int id;
    String mittente;
    String destinatario;
    String oggetto;
    String contenuto;
    boolean importante;
    boolean visualizzata;
    boolean cestino;
    
    
    public Email(String m,String d,String o,String c,boolean i,boolean v,boolean ce){
        mittente=m;
        destinatario=d;
        oggetto=o;
        contenuto=c;
        importante=i;
        visualizzata=v;
        cestino=ce;
    }
}
