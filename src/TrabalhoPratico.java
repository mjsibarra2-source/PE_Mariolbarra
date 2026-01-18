import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;


public class TrabalhoPratico {
    public static void main(String[] args) throws FileNotFoundException {

        //vou criar um scanner para ler input do utilizador

        Scanner sc = new Scanner(System.in);

        //declarar variaveis
        //vou criar uma password caso seja admin, se nao o user entra directo no seu menu

        String user = "", password, adminPassword = "1234", clientPassword = "5678";
        boolean isLogged = false;
        String nomeCliente1;
        String contactoCliente1;
        String emailCliente1;


         /*pergunte o tipo de usuário (ADMIN ou CLIENTE); vou fazer um sout de boas vindas e a perguntar e se é admin
        ou cliente
        */

        do {
            System.out.println("<<<<<<<<<<<< Bem - Vindo >>>>>>>>>>>>");
            System.out.println(" Tipo de utilizador(ADMIN || CLIENTE)");
            user = sc.nextLine();


            //vou criar dois menus separados para ADMIN e CLIENTE com opções adequadas

            switch (user) {
                case "ADMIN":

                    System.out.println("Olá Caro Administrador");
                    System.out.println("Introduza a password");
                    password = sc.nextLine();

                    switch (password) {
                        case "1234":
                            isLogged = true;
                            int opcao = 1;

                            while (opcao != 0) {
                                System.out.println("<<<<<<<<<<<< Menu-Administrador >>>>>>>");
                                System.out.println("<<1.Consultar o Arquivo>>>>>>>>>>>>>>>>");
                                System.out.println("<<2.Total de Vendas/Valor acumulado>>>>");
                                System.out.println("<<3.Total de Lucros>>>>>>>>>>>>>>>>>>>>");
                                System.out.println("<<4.Pesquisar Cliente>>>>>>>>>>>>>>>>>>");
                                System.out.println("<<5.Jogo mais caro/Clientes >>>>>>>>>>>");
                                System.out.println("<<6.Melhor Cliente>>>>>>>>>>>>>>>>>>>>>");
                                System.out.println("<<0.Sair>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
                                opcao = sc.nextInt();
                                sc.nextLine();

                                switch (opcao) {
                                    // 1. Exibir o conteúdo do arquivo na tela.
                                    case 1:
                                        exibirArquivo();
                                        break;

                                    case 2:
                                        // 2. Mostrar o número total de vendas realizadas e o valor total acumulado.

                                        totalVendaValor();


                                        break;

                                    case 3:
                                        // 3. Calcular o lucro total, considerando que a GameStart possui 20% de lucro em cada jogo vendido.
                                        System.out.printf("Lucro total---------------%.2f Euros\n", lucroTotal());


                                        break;

                                    case 4:
                                        /* 4. Dado um idCliente, exibir todas as informações relacionadas a esse cliente (nome, contato, e-mail).*/

                                        int idCliente;
                                        System.out.print("Introduza o Id do Cliente: ");
                                        idCliente = sc.nextInt();
                                        infoCliente(idCliente);

                                        break;

                                    case 5:
                                        // 5. Exibir qual foi o jogo mais caro vendido e os clientes que o compraram.
                                        jogoMaisCaro();
                                        break;

                                    case 6:
                                        //[EXTRA] - Exibir o melhor cliente (nome, contato, e-mail), ou seja, aquele que gastou mais na loja,
                                        //seguido da lista de jogos comprados.

                                        melhorCliente();

                                        break;

                                    case 0:
                                        System.out.println("Até Breve......");
                                        break;

                                }
                            }
                            break;
                        default:
                            System.out.println("Password Inválida");
                            isLogged = false;
                    }
                    break;

                case "CLIENTE":

                    System.out.println("Olá Caro Cliente");

                    isLogged = true;
                    int opcao = 1;

                    while (opcao != 0) {
                        System.out.println("<<<<<<<<<<<< Menu-Cliente >>>>>>>>>>>>>");
                        System.out.println("<<1.Efectuar novo registro>>>>>>>>>>>>>");
                        System.out.println("<<2.Verificar vagas de estacionamento>>");
                        System.out.println("<<3.Jogos disponiveis>>>>>>>>>>>>>>>>>>");
                        System.out.println("<<4.Pesquisar Editora>>>>>>>>>>>>>>>>>>");
                        System.out.println("<<0.Sair >>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
                        opcao = sc.nextInt();
                        sc.nextLine();

                        switch (opcao) {
                            case 1:

                                       /* 1. Simular o registro de um novo cliente.
                                            o Solicitar as informações do cliente (nome, contato, e-mail)
                                        o Exibir uma mensagem confirmando o registro e mostrar os dados inseridos.*/

                                //criei esta variavel booleana para que o menu e repita enquanto o utlizador nao fizer o registo com sucesso


                                boolean registoValido = false;

                                while (registoValido == false) {
                                    System.out.println("Insira nome completo: ");
                                    //trim() para remover os espaços das eztremidades, demos em JavaScript
                                    nomeCliente1 = sc.nextLine().trim();
                                    System.out.println("Insira o numero de Telemovel/Telefone: ");
                                    contactoCliente1 = sc.nextLine().trim();
                                    System.out.println("Insira o Enderoço de Email: ");
                                    emailCliente1 = sc.nextLine().trim();

                                    if (nomeCliente1.length() < 1 || emailCliente1.length() < 1) {
                                        System.out.println("Registo Inválido! Todos os campos devem estar preenchidos!");

                                    } else if (contactoCliente1.length() < 9) {
                                        System.out.println("Lembre-se que o contacto telefonico deve ter 9 digito");
                                    } else {
                                        System.out.println("Registo Efetuado com Sucesso!");
                                        System.out.printf("Novo Utilizador: %s--Contacto: %s--Email: %s ", nomeCliente1, contactoCliente1, emailCliente1);
                                        System.out.println();
                                        registoValido = true;
                                    }
                                }
                                break;

                            // 2. Verificar vagas de estacionamento disponíveis.
                            case 2:

                                System.out.println("Os lugares disponíveis são: ");

                                int soma = 0;

                                for (int i = 1; soma < 121; i++) {
                                    soma += i;
                                    if (soma % 5 == 0) {
                                        System.out.println(" Lugar: " + soma);
                                    }

                                }
                                break;

                            // 3. Exibir todos os títulos de jogos disponíveis (sem repetições).
                            case 3:
                                File file = new File("Ficheiro/GameStart_V2.csv");
                                Scanner in = new Scanner(file);

                                //retirar o cabeçalho
                                String linha = in.nextLine();
                                int contador = 0;
                                String[] jogos1 = new String[125];

                                while (in.hasNextLine()) {
                                    linha = in.nextLine();
                                    String[] linhas = linha.split(";");
                                    jogos1[contador] = linhas[7];
                                    contador++;

                                }
                                in.close();

                                // imprimir apenas jogos únicos
                                for (int i = 0; i < jogos1.length; i++) {


                                    boolean repetido = false;

                                    // verificar se já apareceu antes
                                    for (int j = 0; j < i; j++) {
                                        if (jogos1[i].equals(jogos1[j])) {
                                            repetido = true;
                                            break;
                                        }
                                    }

                                    if (!repetido) {
                                        System.out.println(jogos1[i]);
                                    }
                                }

                                break;

                            case 4:

                                // 4. Dada uma Editora, exibir todas as categorias e os respectivos jogos publicados por ela.
                                System.out.println("Introduza o nome da Editora: ");
                                String nomeEditora = sc.nextLine();

                                pesquisarPorEditora(nomeEditora);
                                break;

                            case 0:
                                System.out.println("Volte em Breve!");
                                System.out.println("A Sair.........");

                                break;


                        }


                    }
                    break;
                default:
                    System.out.println("Inválido! Tem de introduzir ADMIN ou CLIENTE");
            }


        } while (isLogged == false);




        /*Menu ADMIN









         */
        /*              Menu Cliente











         */


    }

    public static void pesquisarPorEditora(String editoraProcurada) throws FileNotFoundException {

        File file = new File("Ficheiro/GameStart_V2.csv");

        //  contar quantos jogos pertencem a editora
        Scanner in = new Scanner(file);
        in.nextLine(); // cabeçalho

        int contador = 0;

        while (in.hasNextLine()) {
            String linha = in.nextLine();
            String[] linhas = linha.split(";");

            if (linhas[5].equals(editoraProcurada)) {
                contador++;
            }
        }

        in.close();

        // criar arrays com o tamanho exato
        String[] categorias = new String[contador];
        String[] jogos = new String[contador];

        //  preencher os arrays
        in = new Scanner(file);
        in.nextLine(); // cabeçalho

        int contador2 = 0;

        while (in.hasNextLine()) {
            String linha = in.nextLine();
            String[] linhas = linha.split(";");

            if (linhas[5].equals(editoraProcurada)) {
                categorias[contador2] = linhas[6];
                jogos[contador2] = linhas[7];
                contador2++;
            }
        }

        in.close();

        // agrupar por categoria

        System.out.println("Resultados para a editora: " + editoraProcurada);
        System.out.println("---------------------------------------------");

        for (int i = 0; i < categorias.length; i++) {

            if (categorias[i] != null) { // categoria ainda não tratada
                String categoriaAtual = categorias[i];

                System.out.println("\nCategoria: " + categoriaAtual);
                System.out.println("----------------------");

                // imprimir todos os jogos desta categoria
                for (int j = 0; j < categorias.length; j++) {
                    if (categorias[j] != null && categorias[j].equals(categoriaAtual)) {
                        String jogoActual = jogos[j];
                        boolean jaImpresso = false;

                        //evitar duplicados
                        for (int k = 0; k < j; k++) {
                            if (categorias[k] != null &&
                                    categorias[k].equals(categoriaAtual) &&
                                    jogos[k].equals(jogoActual)) {
                                jaImpresso = true;
                                break;

                            }
                        }
                        if (!jaImpresso) {
                            System.out.println(" - " + jogoActual);
                        }


                    }
                }
                for (int j = 0; j < categorias.length; j++) {
                    if (categorias[j] != null && categorias[j].equals(categoriaAtual)) {
                        categorias[j] = null;
                    }
                }

            }
        }
    }

    public static void exibirArquivo() throws FileNotFoundException {
        File file = new File("Ficheiro/GameStart_V2.csv");
        Scanner sc = new Scanner(file);

        while (sc.hasNextLine()) {
            String linha = sc.nextLine();
            System.out.println(linha);
        }
        sc.close();
    }

    public static void totalVendaValor() throws FileNotFoundException {

        Scanner sc = new Scanner(new File("Ficheiro/GameStart_V2.csv"));
        //eliminar o cabeçalho
        sc.nextLine();
        double totalValor = 0;
        int contador = 0;

        while (sc.hasNextLine()) {
            String linha = sc.nextLine();
            String[] linhas = linha.split(";");
            double valor = Double.parseDouble(linhas[8]);
            totalValor += valor;
            contador++;
        }
        System.out.println("Total de vendas-----" + contador + " Jogos Vendidos!");
        //eu sei que nao demos printf nas Aulas mas demos nas aulas do Mário, sem isto a apresentação do numero
        //seria muito grande
        System.out.printf("Valor Total Acumulado-----%.2f Euros\n", totalValor);
    }

    public static double lucroTotal() throws FileNotFoundException {
        Scanner sc = new Scanner(new File("Ficheiro/GameStart_V2.csv"));
        double totalValor = 0;
        sc.nextLine();

        while (sc.hasNextLine()) {
            String linha = sc.nextLine();
            String[] linhas = linha.split(";");
            double valor = Double.parseDouble(linhas[8]);
            totalValor += valor;
        }

        return totalValor * 1.2;
    }

    public static void infoCliente(int cliente) throws FileNotFoundException {

        Scanner sc = new Scanner(new File("Ficheiro/GameStart_V2.csv"));
        //eliminar o cabeçalho
        sc.nextLine();
        int idCliente = 0;
        String nome = "";
        String contacto = "";
        String email = "";


        while (sc.hasNextLine()) {
            String linha = sc.nextLine();
            String[] linhas = linha.split(";");
            idCliente = Integer.parseInt(linhas[1]);
            nome = linhas[2];
            contacto = linhas[3];
            email = linhas[4];


            if (idCliente == cliente) {


                System.out.println("Nome----------------" + nome);
                System.out.println("Contacto------------" + contacto);
                System.out.println("Email-------------" + email);

                break;

                //colquei este break aqui pois nao me interessa todos os registos de cada cliente, por isso encontrando
                //o cliente baste que ele faça este if uma vez

            }

        }
    }

    public static void jogoMaisCaro() throws FileNotFoundException {
        Scanner sc = new Scanner(new File("Ficheiro/GameStart_V2.csv"));
        //eliminar o cabeçalho
        sc.nextLine();

        double valorJogo;
        double valorJogoCaro = 0;
        String comprador;
        String compradorMaisCaro = "";
        String jogoMaisCaro = "";
        String jogo = "";

        while (sc.hasNextLine()) {
            String linha = sc.nextLine();
            String[] linhas = linha.split(";");
            valorJogo = Double.parseDouble(linhas[8]);
            jogo = linhas[7];

            if (valorJogo > valorJogoCaro) {
                valorJogoCaro = valorJogo;
                jogoMaisCaro = jogo;
            }

        }
        sc.close();

        System.out.println("Jogo mais caro----" + jogoMaisCaro);
        System.out.println("Valor-----------------------" + valorJogoCaro + " Euros");
        System.out.println("--------------Compradores--------------");

        Scanner in = new Scanner(new File("Ficheiro/GameStart_V2.csv"));
        //elimino o cabeçalho
        in.nextLine();

        while (in.hasNextLine()) {
            String linha = in.nextLine();
            String[] linhas = linha.split(";");
            jogo = linhas[7];
            comprador = linhas[2];

            if (jogo.equals(jogoMaisCaro)) {
                compradorMaisCaro = comprador;
                System.out.println(comprador);
            }
        }


    }

    public static void melhorCliente() throws FileNotFoundException {

        // 1) Primeira leitura: contar linhas úteis
        Scanner sc = new Scanner(new File("Ficheiro/GameStart_V2.csv"));
        sc.nextLine(); // ignorar cabeçalho

        int contador = 0;
        while (sc.hasNextLine()) {
            sc.nextLine();
            contador++;
        }
        sc.close();

        // 2) Criar array de objetos Venda
        Venda[] vendas = new Venda[contador];

        // 3) Segunda leitura: preencher o array
        sc = new Scanner(new File("Ficheiro/GameStart_V2.csv"));
        sc.nextLine(); // ignorar cabeçalho

        int i = 0;
        while (sc.hasNextLine()) {
            String linha = sc.nextLine();
            String[] campos = linha.split(";");

            vendas[i] = new Venda(
                    campos[0],
                    Integer.parseInt(campos[1]),
                    campos[2],
                    campos[3],
                    campos[4],
                    campos[5],
                    campos[6],
                    campos[7],
                    Double.parseDouble(campos[8])
            );
            i++;
        }
        sc.close();

        // 4) Criar arrays auxiliares para acumular totais por cliente
        int[] ids = new int[contador];
        double[] totais = new double[contador];
        int numClientes = 0;

        // 5) Preencher arrays de clientes e totais
        for (int i2 = 0; i2 < vendas.length; i2++) {
            Venda v = vendas[i2];
            int id = v.idCliente;
            double valor = v.valor;

            // Verificar se o cliente já existe no array ids
            int pos = -1;
            for (int j = 0; j < numClientes; j++) {
                if (ids[j] == id) {
                    pos = j;
                    break;
                }
            }

            // Se não existe adiciona novo cliente
            if (pos == -1) {
                ids[numClientes] = id;
                totais[numClientes] = valor;
                numClientes++;
            } else {
                // Se já existe, acumula o valor
                totais[pos] += valor;
            }
        }

        //  Encontrar o cliente com maior total
        double maiorTotal = 0;
        int melhorId = -1;

        for (int j = 0; j < numClientes; j++) {
            if (totais[j] > maiorTotal) {
                maiorTotal = totais[j];
                melhorId = ids[j];
            }
        }


        //  Mostrar dados do melhor cliente
        for (int i3 = 0; i3 < vendas.length; i3++) {
            Venda v = vendas[i3];
            if (v.idCliente == melhorId) {
                System.out.println("===== MELHOR CLIENTE =====");
                System.out.println("ID Cliente: " + melhorId);
                System.out.println("Nome: " + v.nomeCliente);
                System.out.println("Contacto: " + v.contacto);
                System.out.println("Email: " + v.email);
                System.out.printf("Total gasto: %.2f€\n", maiorTotal);
                break;
            }
        }
        System.out.println("Lista de Jogos Comprados");
        for (int j = 0; j < vendas.length; j++) {
            Venda v0 = vendas[j];
            if (v0.idCliente == melhorId) {
                System.out.println(v0.jogo);
            }
        }
    }
}



