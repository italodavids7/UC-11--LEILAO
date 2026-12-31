import java.sql.SQLException;
import javax.swing.table.DefaultTableModel;

public class vendasVIEW extends javax.swing.JFrame {
    public vendasVIEW() {
        initComponents();
        jScrollPane1.setPreferredSize(new java.awt.Dimension(520, 260));
        listaProdutos.setRowHeight(24);
        pack();
    }

    public void carregarVendas() throws SQLException {
        DefaultTableModel modelo = (DefaultTableModel) listaProdutos.getModel();
        modelo.setRowCount(0);
        for (ProdutosDTO produto : new ProdutosDAO().listarProdutosVendidos()) {
            modelo.addRow(new Object[]{produto.getId(), produto.getNome(),
                produto.getValor(), produto.getStatus()});
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        jScrollPane1 = new javax.swing.JScrollPane();
        listaProdutos = new javax.swing.JTable();
        jLabel1 = new javax.swing.JLabel();
        btnVoltar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Vendas");
        listaProdutos.setModel(new DefaultTableModel(new Object[][]{},
                new String[]{"ID", "Nome", "Valor", "Status"}) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        });
        jScrollPane1.setViewportView(listaProdutos);
        getContentPane().add(jScrollPane1, java.awt.BorderLayout.CENTER);
        jLabel1.setFont(new java.awt.Font("Lucida Fax", 0, 18));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Produtos vendidos");
        getContentPane().add(jLabel1, java.awt.BorderLayout.NORTH);
        btnVoltar.setText("Voltar");
        btnVoltar.addActionListener(this::btnVoltarActionPerformed);
        getContentPane().add(btnVoltar, java.awt.BorderLayout.SOUTH);
        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnVoltarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVoltarActionPerformed
        dispose();
    }//GEN-LAST:event_btnVoltarActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnVoltar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable listaProdutos;
    // End of variables declaration//GEN-END:variables
}
