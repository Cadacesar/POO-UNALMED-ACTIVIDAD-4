package IGU;

import excepciones.Logica;
        
public class Ventana1 extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Ventana1.class.getName());

    public Ventana1() {
        initComponents();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        Title = new javax.swing.JLabel();
        Subt1 = new javax.swing.JLabel();
        Num = new javax.swing.JLabel();
        Input1 = new javax.swing.JTextField();
        Calc1 = new javax.swing.JButton();
        Result1 = new javax.swing.JLabel();
        finally1 = new javax.swing.JLabel();
        Subt2 = new javax.swing.JLabel();
        VolvText1 = new javax.swing.JButton();
        Result2 = new javax.swing.JLabel();
        finally2 = new javax.swing.JLabel();
        btnclear = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        Title.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        Title.setText("Excepciones");

        Subt1.setText("Excepción división cero:");

        Num.setText("Numerador:");

        Calc1.setText("Calcular");
        Calc1.addActionListener(this::Calc1ActionPerformed);

        Result1.setText("Resultado: ");

        Subt2.setText("Excepción objeto nulo:");

        VolvText1.setText("Volver objeto a texto");
        VolvText1.addActionListener(this::VolvText1ActionPerformed);

        Result2.setText("Resultado: ");

        btnclear.setText("Limpiar");
        btnclear.addActionListener(this::btnclearActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(finally1, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(Subt1)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(Num)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(Input1, javax.swing.GroupLayout.PREFERRED_SIZE, 71, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(Calc1)
                            .addComponent(Result1, javax.swing.GroupLayout.PREFERRED_SIZE, 165, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 61, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(Subt2)
                            .addComponent(Result2, javax.swing.GroupLayout.PREFERRED_SIZE, 201, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(btnclear)
                                .addComponent(finally2, javax.swing.GroupLayout.PREFERRED_SIZE, 191, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(VolvText1, javax.swing.GroupLayout.PREFERRED_SIZE, 173, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addContainerGap())))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(180, 180, 180)
                .addComponent(Title)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(Title)
                .addGap(35, 35, 35)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(Subt1)
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(Num)
                            .addComponent(Input1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addComponent(Calc1))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(Subt2)
                        .addGap(18, 18, 18)
                        .addComponent(VolvText1)
                        .addGap(18, 18, 18)
                        .addComponent(Result2)))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(finally2))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addComponent(Result1)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(finally1, javax.swing.GroupLayout.PREFERRED_SIZE, 14, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 43, Short.MAX_VALUE)
                .addComponent(btnclear)
                .addContainerGap())
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void Calc1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Calc1ActionPerformed
        int numEleg = Integer.parseInt(Input1.getText());
        try {
            Logica.divCero(numEleg);
            Result1.setText("el resultado es:" );
        }
        catch (ArithmeticException e) {
            Result1.setText("Resultado: División por cero" );
        }
        finally {
            finally1.setText("Ingresando al primer finally");
        }
    }//GEN-LAST:event_Calc1ActionPerformed

    private void VolvText1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_VolvText1ActionPerformed
        try {
            Object object = null;
            Logica.objErr(object);
            Result2.setText("Imprimiendo objeto");
        }
        catch (ArithmeticException e) {
            Result2.setText("Resultado: División por cero" );
        }
        catch (Exception e) {
            Result2.setText("Resultado: Ocurrió una excepción" );
        }
        finally {
            finally2.setText("Ingresando al segundo finally");
        }
    }//GEN-LAST:event_VolvText1ActionPerformed

    private void btnclearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnclearActionPerformed
        Result1.setText("Resultado: " );
        Result2.setText("Resultado: ");
        finally1.setText("");
        finally2.setText("");
        Input1.setText("");
        
    }//GEN-LAST:event_btnclearActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Calc1;
    private javax.swing.JTextField Input1;
    private javax.swing.JLabel Num;
    private javax.swing.JLabel Result1;
    private javax.swing.JLabel Result2;
    private javax.swing.JLabel Subt1;
    private javax.swing.JLabel Subt2;
    private javax.swing.JLabel Title;
    private javax.swing.JButton VolvText1;
    private javax.swing.JButton btnclear;
    private javax.swing.JLabel finally1;
    private javax.swing.JLabel finally2;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
