public import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Random;
import java.net.URL; // Necessário para carregar recursos (imagens)

public class PedraPapelTesoura extends JFrame {

    private JLabel labelInstrucao;
    private JLabel labelResultado;
    private JLabel labelPlacar;
    private JButton botaoPedra;
    private JButton botaoPapel;
    private JButton botaoTesoura;

    // Novos componentes para exibir as imagens das jogadas
    private JLabel imagemJogador;
    private JLabel imagemComputador;

    private int vitoriasJogador = 0;
    private int vitoriasComputador = 0;

    public PedraPapelTesoura() {
        super("Jogo: Pedra, Papel ou Tesoura");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(600, 500); // Aumentei o tamanho da janela para as imagens
        this.setLocationRelativeTo(null);
        this.setLayout(new BorderLayout(10, 10));

        JPanel painelTopo = new JPanel();
        JPanel painelCentro = new JPanel(new GridLayout(1, 2, 10, 10)); // Painel central para imagens
        JPanel painelBotoes = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 20)); // Painel para os botões
        JPanel painelBaixo = new JPanel(new GridLayout(2, 1));

        labelInstrucao = new JLabel("Escolha sua jogada!");
        labelInstrucao.setFont(new Font("Arial", Font.BOLD, 22));
        labelInstrucao.setHorizontalAlignment(SwingConstants.CENTER);

        labelResultado = new JLabel("O jogo vai começar...");
        labelResultado.setFont(new Font("Arial", Font.PLAIN, 18));
        labelResultado.setHorizontalAlignment(SwingConstants.CENTER);
        
        labelPlacar = new JLabel("Placar: Você 0 x 0 Computador");
        labelPlacar.setFont(new Font("Arial", Font.ITALIC, 16));
        labelPlacar.setHorizontalAlignment(SwingConstants.CENTER);

        // Inicializando os JLabels para as imagens sem imagem inicialmente
        imagemJogador = new JLabel();
        imagemComputador = new JLabel();
        imagemJogador.setHorizontalAlignment(SwingConstants.CENTER);
        imagemComputador.setHorizontalAlignment(SwingConstants.CENTER);
        imagemJogador.setBorder(BorderFactory.createTitledBorder("Sua Jogada"));
        imagemComputador.setBorder(BorderFactory.createTitledBorder("Computador"));
        
        // Carrega uma imagem inicial (talvez um '?' ou mão fechada padrão)
        // Por enquanto, vamos deixar sem imagem e exibir apenas após a primeira jogada.
        // Se quiser uma imagem inicial, crie uma imagem "inicial.png" e use:
        // imagemJogador.setIcon(carregarImagem("inicial.png"));
        // imagemComputador.setIcon(carregarImagem("inicial.png"));


        botaoPedra = new JButton("Pedra");
        botaoPapel = new JButton("Papel");
        botaoTesoura = new JButton("Tesoura");
        
        Font fonteBotoes = new Font("Arial", Font.BOLD, 16);
        botaoPedra.setFont(fonteBotoes);
        botaoPapel.setFont(fonteBotoes);
        botaoTesoura.setFont(fonteBotoes);

        botaoPedra.addActionListener(e -> jogar("PEDRA"));
        botaoPapel.addActionListener(e -> jogar("PAPEL"));
        botaoTesoura.addActionListener(e -> jogar("TESOURA"));

        painelTopo.add(labelInstrucao);

        painelBotoes.add(botaoPedra);
        painelBotoes.add(botaoPapel);
        painelBotoes.add(botaoTesoura);

        painelCentro.add(imagemJogador);
        painelCentro.add(imagemComputador);

        painelBaixo.add(labelResultado);
        painelBaixo.add(labelPlacar);

        this.add(painelTopo, BorderLayout.NORTH);
        this.add(painelCentro, BorderLayout.CENTER); // Agora o centro tem as imagens
        this.add(painelBotoes, BorderLayout.SOUTH); // Os botões foram para o sul
        this.add(painelBaixo, BorderLayout.SOUTH); // Não podemos ter dois BorderLayout.SOUTH. Vamos ajustar.

        // Ajuste: Vamos colocar os botões em um painel, e o resultado/placar em outro, e adicionar esses dois ao SOUTH.
        JPanel painelRodape = new JPanel(new BorderLayout()); // Novo painel para o rodapé
        painelRodape.add(painelBotoes, BorderLayout.NORTH); // Botões acima
        painelRodape.add(painelBaixo, BorderLayout.CENTER); // Resultado/Placar abaixo

        this.add(painelRodape, BorderLayout.SOUTH);


        this.setVisible(true);
    }

    /**
     * Carrega uma imagem de um arquivo e retorna um ImageIcon.
     * @param nomeArquivo O nome do arquivo da imagem (ex: "pedra.png").
     * @return Um ImageIcon redimensionado, ou null se a imagem não for encontrada.
     */
    private ImageIcon carregarImagem(String nomeArquivo) {
        // Tenta carregar a imagem da pasta "img" que está no classpath
        URL urlImagem = getClass().getResource("/img/" + nomeArquivo);
        if (urlImagem != null) {
            ImageIcon iconeOriginal = new ImageIcon(urlImagem);
            // Redimensiona a imagem para um tamanho adequado (ex: 150x150 pixels)
            Image imagem = iconeOriginal.getImage();
            Image imagemRedimensionada = imagem.getScaledInstance(150, 150, Image.SCALE_SMOOTH);
            return new ImageIcon(imagemRedimensionada);
        } else {
            System.err.println("Imagem não encontrada: /img/" + nomeArquivo);
            return null;
        }
    }

    private void jogar(String escolhaDoJogador) {
        String[] opcoes = {"PEDRA", "PAPEL", "TESOURA"};
        String escolhaDoComputador = opcoes[new Random().nextInt(opcoes.length)];

        String resultadoFinal;

        // Atualiza as imagens das jogadas
        imagemJogador.setIcon(carregarImagem(escolhaDoJogador.toLowerCase() + ".png"));
        imagemComputador.setIcon(carregarImagem(escolhaDoComputador.toLowerCase() + ".png"));


        if (escolhaDoJogador.equals(escolhaDoComputador)) {
            resultadoFinal = "Empate!";
        } else if ((escolhaDoJogador.equals("PEDRA") && escolhaDoComputador.equals("TESOURA")) ||
                   (escolhaDoJogador.equals("TESOURA") && escolhaDoComputador.equals("PAPEL")) ||
                   (escolhaDoJogador.equals("PAPEL") && escolhaDoComputador.equals("PEDRA"))) {
            resultadoFinal = "Você ganhou!";
            vitoriasJogador++;
        } else {
            resultadoFinal = "Você perdeu!";
            vitoriasComputador++;
        }

        labelResultado.setText("Você: " + escolhaDoJogador + " | Computador: " + escolhaDoComputador + ". " + resultadoFinal);
        labelPlacar.setText("Placar: Você " + vitoriasJogador + " x " + vitoriasComputador + " Computador");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PedraPapelTesoura());
    }
} {
    
}
