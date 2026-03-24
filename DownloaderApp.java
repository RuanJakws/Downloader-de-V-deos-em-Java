import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedReader;
import java.io.InputStreamReader;

public class DownloaderApp {

    public static void main(String[] args) {

        JFrame janela = new JFrame("Downloader de Vídeos");
        janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        janela.setSize(600, 500);
        janela.setLayout(null);

        JTextField campoTexto = new JTextField();
        campoTexto.setBounds(100, 50, 400, 30);
        janela.add(campoTexto);

        JButton botao = new JButton("Baixar Vídeo");
        botao.setBounds(200, 100, 200, 40);
        janela.add(botao);

        JTextArea log = new JTextArea();
        JScrollPane scroll = new JScrollPane(log);
        scroll.setBounds(50, 170, 500, 250);
        janela.add(scroll);

        botao.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                String url = campoTexto.getText();

                if (url.isEmpty()) {
                    log.append("Digite uma URL!\n");
                    return;
                }

                log.append("Iniciando download...\n");

                
                new Thread(() -> {
                    try {
                        ProcessBuilder pb = new ProcessBuilder(
                                "yt-dlp",
                                "-o", "video.mp4",
                                url
                        );

                        pb.redirectErrorStream(true);
                        Process process = pb.start();

                        BufferedReader reader = new BufferedReader(
                                new InputStreamReader(process.getInputStream())
                        );

                        String line;
                        while ((line = reader.readLine()) != null) {
                            log.append(line + "\n");
                        }

                        int exitCode = process.waitFor();
                        log.append("Finalizado com código: " + exitCode + "\n");

                    } catch (Exception ex) {
                        log.append("Erro: " + ex.getMessage() + "\n");
                    }
                }).start();
            }
        });

        janela.setVisible(true);
    }
}
