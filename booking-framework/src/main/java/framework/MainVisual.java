package framework;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Aplicação 1: Customização para o contexto de Clínicas Médicas com variáveis manipuláveis
 */
class MedicalBooking extends FrameworkAgendamentoWeb {
    private boolean planoComCarencia;

    public MedicalBooking(boolean planoComCarencia) {
        this.planoComCarencia = planoComCarencia;
    }

    @Override
    protected boolean verificarRestricoesCliente(String clienteId) {
        MainVisual.log("[MedicalBooking - Hotspot] Checando restrições para o Paciente: " + clienteId);
        if (planoComCarencia) {
            MainVisual.log("[MedicalBooking - RESTRICAO] Erro: Paciente com carência ativa no plano de saúde!");
            return false;
        }
        MainVisual.log("[MedicalBooking - OK] Paciente liberado sem carência.");
        return true;
    }

    @Override
    protected double calcularValorReserva(double valorBase) {
        MainVisual.log("[MedicalBooking - Hotspot] Aplicando taxa de coparticipação de 20% sobre a consulta médica.");
        return valorBase * 0.20;
    }
}

/**
 * Aplicação 2: Customização para o contexto de Hotelaria com variáveis manipuláveis
 */
class HotelBooking extends FrameworkAgendamentoWeb {
    private boolean possuiNoShow;
    private double taxaLimpezaAdicional;

    public HotelBooking(boolean possuiNoShow, double taxaLimpezaAdicional) {
        this.possuiNoShow = possuiNoShow;
        this.taxaLimpezaAdicional = taxaLimpezaAdicional;
    }

    @Override
    protected boolean verificarRestricoesCliente(String clienteId) {
        MainVisual.log("[HotelBooking - Hotspot] Consultando histórico de segurança do Hóspede: " + clienteId);
        if (possuiNoShow) {
            MainVisual.log("[HotelBooking - RESTRICAO] Erro: Hóspede marcado com alto índice de No-Show (Cancelamentos sem aviso)!");
            return false;
        }
        MainVisual.log("[HotelBooking - OK] Perfil do hóspede aprovado com sucesso.");
        return true;
    }

    @Override
    protected double calcularValorReserva(double valorBase) {
        MainVisual.log("[HotelBooking - Hotspot] Adicionando ISS (5%) + Taxa de Higienização customizada de R$ " + taxaLimpezaAdicional);
        return valorBase + (valorBase * 0.05) + taxaLimpezaAdicional;
    }
}

/**
 * INTERFACE GRÁFICA DE APRESENTAÇÃO E MANIPULAÇÃO DO FRAMEWORK
 */
public class MainVisual extends JFrame {
    private JComboBox<String> comboApp;
    private JTextField txtClienteId, txtHorario, txtValorBase, txtTaxaExtra;
    private JCheckBox chkRestricao;
    private JTextArea areaConsole;
    private static JTextArea staticConsole; // Para desviar as saídas do framework para a tela

    public MainVisual() {
        setTitle("Dashboard de Reuso - Framework de Agendamento Híbrido");
        setSize(750, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        // --- PAINEL SUPERIOR: ENTRADA DE DADOS ---
        JPanel painelControle = new JPanel(new GridLayout(6, 2, 5, 5));
        painelControle.setBorder(BorderFactory.createTitledBorder("Mecanismo de Injeção de Variáveis (Hotspots)"));

        painelControle.add(new JLabel(" Selecione a Aplicação Virtual:"));
        comboApp = new JComboBox<>(new String[]{"MedicalBooking (Clínica Médica)", "HotelBooking (Hotelaria/Resort)"});
        painelControle.add(comboApp);

        painelControle.add(new JLabel(" ID do Cliente / Identificador:"));
        txtClienteId = new JTextField("PACIENTE-77");
        painelControle.add(txtClienteId);

        painelControle.add(new JLabel(" Horário / Período solicitado:"));
        txtHorario = new JTextField("14:30");
        painelControle.add(txtHorario);

        painelControle.add(new JLabel(" Valor Base da Operação (R$):"));
        txtValorBase = new JTextField("250.0");
        painelControle.add(txtValorBase);

        painelControle.add(new JLabel(" Taxa Limpeza Extra (Apenas para Hotel - R$):"));
        txtTaxaExtra = new JTextField("75.0");
        txtTaxaExtra.setEnabled(false); // Inicia desativado pois o padrão é Clínica Médica
        painelControle.add(txtTaxaExtra);

        chkRestricao = new JCheckBox("Forçar Ativação de Restrição no Cliente (Simular Falha no Hotspot 1)");
        painelControle.add(chkRestricao);
        painelControle.add(new JLabel("")); // Espaço em branco

        // --- PAINEL CENTRAL: O SIMULADOR DE CONSOLE ---
        JPanel painelConsole = new JPanel(new BorderLayout());
        painelConsole.setBorder(BorderFactory.createTitledBorder("Saída Coordenada pelo Núcleo do Framework (Template Method)"));
        areaConsole = new JTextArea();
        areaConsole.setEditable(false);
        areaConsole.setBackground(Color.BLACK);
        areaConsole.setForeground(new Color(0, 255, 0)); // Fonte verde clássica de terminal
        areaConsole.setFont(new Font("Consolas", Font.PLAIN, 12));
        staticConsole = areaConsole;
        
        JScrollPane scroll = new JScrollPane(areaConsole);
        painelConsole.add(scroll, BorderLayout.CENTER);

        // --- PAINEL INFERIOR: BOTÃO DE DISPARO ---
        JButton btnExecutar = new JButton("Disparar Processamento do Framework");
        btnExecutar.setFont(new Font("Arial", Font.BOLD, 14));
        btnExecutar.setBackground(new Color(50, 150, 250));
        btnExecutar.setForeground(Color.WHITE);

        // --- LÓGICA DE INTERAÇÃO DOS COMPONENTES VISUAIS ---
        comboApp.addActionListener(e -> {
            if (comboApp.getSelectedIndex() == 0) {
                txtClienteId.setText("PACIENTE-77");
                txtHorario.setText("14:30");
                txtValorBase.setText("250.0");
                txtTaxaExtra.setEnabled(false);
                chkRestricao.setText("Forçar Ativação de Restrição no Cliente (Simular Falha no Hotspot 1)");
            } else {
                txtClienteId.setText("HÓSPEDE-104");
                txtHorario.setText("Entrada: 12/08");
                txtValorBase.setText("600.0");
                txtTaxaExtra.setEnabled(true);
                chkRestricao.setText("Forçar Histórico de No-Show (Simular Falha no Hotspot 1)");
            }
        });

        btnExecutar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                areaConsole.setText(""); // Limpa tela
                try {
                    String cliente = txtClienteId.getText();
                    String horario = txtHorario.getText();
                    double valor = Double.parseDouble(txtValorBase.getText());
                    boolean aplicarBloqueio = chkRestricao.isSelected();

                    if (comboApp.getSelectedIndex() == 0) {
                        // Executa a instância Médica injetando a variável manipulada da tela
                        FrameworkAgendamentoWeb appMedica = new MedicalBooking(aplicarBloqueio);
                        appMedica.processarAgendamento(cliente, horario, valor);
                    } else {
                        // Executa a instância de Hotelaria injetando as variáveis manipuladas da tela
                        double taxaLimpeza = Double.parseDouble(txtTaxaExtra.getText());
                        FrameworkAgendamentoWeb appHotel = new HotelBooking(aplicarBloqueio, taxaLimpeza);
                        appHotel.processarAgendamento(cliente, horario, valor);
                    }
                } catch (NumberFormatException ex) {
                    log("[ERRO DE ENTRADA] Certifique-se de preencher os valores numéricos corretamente!");
                }
            }
        });

        add(painelControle, BorderLayout.NORTH);
        add(painelConsole, BorderLayout.CENTER);
        add(btnExecutar, BorderLayout.SOUTH);
    }

    // Método utilitário para escrever as saídas do framework na tela de forma limpa
    public static void log(String mensagem) {
        if (staticConsole != null) {
            staticConsole.append(mensagem + "\n");
        }
    }

    public static void main(String[] args) {
        // Alinha o estilo visual padrão do sistema
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch(Exception e){}
        
        SwingUtilities.invokeLater(() -> {
            new MainVisual().setVisible(true);
        });
    }
}