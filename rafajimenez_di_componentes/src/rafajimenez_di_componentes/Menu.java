/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package rafajimenez_di_componentes;

import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import javax.swing.Timer;

/**
 *
 * @author Rafa
 */
public class Menu extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Menu.class.getName());

    /**
     * Creates new form Menu
     */
public Menu() {
    initComponents();
    setTitle("Menú Super Mario");
    setSize(1600, 800);
    setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    setLocationRelativeTo(null);

    JLayeredPane layeredPane = new JLayeredPane();
    layeredPane.setBounds(0, 0, 1600, 800);
    setContentPane(layeredPane);

    ImageIcon bgIcon = new ImageIcon(getClass().getResource("/super mario/background.jpg"));
    Image bgImg = bgIcon.getImage().getScaledInstance(1600, 800, Image.SCALE_SMOOTH);
    jLabel1.setIcon(new ImageIcon(bgImg));
    jLabel1.setBounds(0, 0, 1600, 800);
    layeredPane.add(jLabel1, Integer.valueOf(0));

    jButton1.setText("Jugar");
    jButton1.setBounds(650, 300, 200, 60);
    layeredPane.add(jButton1, Integer.valueOf(1));

    jButton2.setText("Salir");
    jButton2.setBounds(650, 400, 200, 60);
    layeredPane.add(jButton2, Integer.valueOf(1));


    funciones_raton();
    marioYLugi(layeredPane);
}


private boolean esMario = true;

public void marioYLugi(JLayeredPane layeredPane) {
    try {

        final ImageIcon marioIcon = new ImageIcon(getClass().getResource("/super mario/mario.png"));
        final ImageIcon luigiIcon = new ImageIcon(getClass().getResource("/super mario/luigi.png"));
        ImageIcon booIcon = new ImageIcon(getClass().getResource("/super mario/boo.png"));
        ImageIcon booIcon2 = new ImageIcon(getClass().getResource("/super mario/boo_scared.png"));
        
        jLabel4 = new JLabel("Super Mario", SwingConstants.CENTER);
        jLabel4.setBounds(550, 50, 400, 60);
        jLabel4.setFont(new Font("Arial", Font.BOLD, 50));
        jLabel4.setForeground(Color.RED);
        layeredPane.add(jLabel4, Integer.valueOf(5));

        final ImageIcon mario = new ImageIcon(marioIcon.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH));
        final ImageIcon luigi = new ImageIcon(luigiIcon.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH));
        ImageIcon boo1 = new ImageIcon(booIcon.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH));
        ImageIcon boo2 = new ImageIcon(booIcon2.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH));


        JLabel personaje = new JLabel(mario);
        personaje.setBounds(100, 20, 50, 50);
        layeredPane.add(personaje, Integer.valueOf(5));
        
        jLabel3.setIcon(boo1);
        jLabel3.setBounds(300, 20, 50, 50);
        layeredPane.add(jLabel3, Integer.valueOf(5));


        personaje.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                if (esMario) {
                    personaje.setIcon(luigi);
                    esMario = false;
                } else {
                    personaje.setIcon(mario);
                    esMario = true;
                }
            }
        });


    } catch (Exception ex) {
        ex.printStackTrace();
    }
}

private boolean booVisible = true;

public void funciones_raton() {

    jButton1.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            jButton1.setBackground(Color.RED);
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            jButton1.setBackground(null);
        }
    });

    jButton2.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            jButton2.setBackground(Color.GREEN);
        }
        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            jButton2.setBackground(null);
        }
    });

    ImageIcon booIcon = new ImageIcon(getClass().getResource("/super mario/boo.png"));
    ImageIcon booIcon2 = new ImageIcon(getClass().getResource("/super mario/boo_scared.png"));
    ImageIcon boo1 = new ImageIcon(booIcon.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH));
    ImageIcon boo2 = new ImageIcon(booIcon2.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH));

    jLabel3.addMouseListener(new java.awt.event.MouseAdapter() {
        @Override
        public void mouseEntered(java.awt.event.MouseEvent evt) {
            if (booVisible) {
                jLabel3.setIcon(boo2);
                booVisible = false;
            } else {
                jLabel3.setIcon(boo1);
                booVisible = true;
            }
        }

        @Override
        public void mouseExited(java.awt.event.MouseEvent evt) {
            jLabel3.setIcon(boo1);
            booVisible = true;
        }
    });
}






    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jDialog1 = new javax.swing.JDialog();
        jDialog2 = new javax.swing.JDialog();
        jDialog3 = new javax.swing.JDialog();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();

        javax.swing.GroupLayout jDialog1Layout = new javax.swing.GroupLayout(jDialog1.getContentPane());
        jDialog1.getContentPane().setLayout(jDialog1Layout);
        jDialog1Layout.setHorizontalGroup(
            jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        jDialog1Layout.setVerticalGroup(
            jDialog1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jDialog2Layout = new javax.swing.GroupLayout(jDialog2.getContentPane());
        jDialog2.getContentPane().setLayout(jDialog2Layout);
        jDialog2Layout.setHorizontalGroup(
            jDialog2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        jDialog2Layout.setVerticalGroup(
            jDialog2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jDialog3Layout = new javax.swing.GroupLayout(jDialog3.getContentPane());
        jDialog3.getContentPane().setLayout(jDialog3Layout);
        jDialog3Layout.setHorizontalGroup(
            jDialog3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        jDialog3Layout.setVerticalGroup(
            jDialog3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jButton1.setText("jButton1");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton2.setText("jButton2");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jLabel1.setText("jLabel1");

        jLabel2.setText("MarioyLuigi");

        jLabel3.setText("boo");

        jLabel4.setText("Super Mario");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(51, 51, 51))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(159, 159, 159)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jButton2)
                            .addComponent(jButton1)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(170, 170, 170)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 37, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(104, 104, 104)
                        .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 153, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(143, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(jLabel2)
                .addGap(7, 7, 7)
                .addComponent(jLabel3)
                .addGap(5, 5, 5)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 26, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(63, 63, 63)
                .addComponent(jButton1)
                .addGap(18, 18, 18)
                .addComponent(jButton2)
                .addGap(44, 44, 44))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
    final int[] tiempo = {10};
    jLabel4.setVisible(true);

    Timer timer = new Timer(1000, e -> {
        jLabel4.setText("Iniciando " + tiempo[0]);
        tiempo[0]--;
        if (tiempo[0] < 0) {
            ((Timer)e.getSource()).stop();
            Game juego = new Game();
            juego.setVisible(true);
            this.dispose();
        }
    });
    timer.start();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
System.exit(0);
    }//GEN-LAST:event_jButton2ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new Menu().setVisible(true));
       
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JDialog jDialog1;
    private javax.swing.JDialog jDialog2;
    private javax.swing.JDialog jDialog3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    // End of variables declaration//GEN-END:variables
}
