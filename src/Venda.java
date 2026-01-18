
public class Venda {

    String idVenda;
    int idCliente;
    String nomeCliente;
    String contacto;
    String email;
    String editora;
    String categoria;
    String jogo;
    double valor;

 public Venda(String idVenda,int idCliente,String nomeCliente,String contacto,String email, String editora, String categoria
 , String jogo,  double valor) {

     this.idVenda = idVenda;
     this.idCliente= idCliente;
     this.nomeCliente= nomeCliente;
     this.contacto= contacto;
     this.email= email;
     this.editora = editora;
     this.categoria = categoria;
     this.jogo=jogo;
     this.valor=valor;
 }


}
