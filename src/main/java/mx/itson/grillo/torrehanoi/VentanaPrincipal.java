
package mx.itson.grillo.torrehanoi;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author CHOPER
 */
public class VentanaPrincipal extends javax.swing.JFrame {
    
    int ContNumMov = 0;
    Pila PilaTorreA;
    Pila PilaTorreB;
    Pila PilaTorreC;
    
    DefaultTableModel ModeloTablaTorreA, ModeloTablaTorreB, ModeloTablaTorreC;
    
    int Objetivo = 0;
    
    double NumMinMov = 0;
    
    boolean Stop = false;
    

    /**
     * Creates new form VentanaPrincipal
     */
    public VentanaPrincipal() {
        initComponents();
        ModeloTablaTorreA = (DefaultTableModel) TorreA.getModel();
        ModeloTablaTorreA.setRowCount(10);
        
       ModeloTablaTorreB = (DefaultTableModel) TorreB.getModel();
        ModeloTablaTorreB.setRowCount(10);
        
        ModeloTablaTorreC = (DefaultTableModel) TorreC.getModel();
        ModeloTablaTorreC.setRowCount(10);
        
        DefaultTableCellRenderer renderA = new DefaultTableCellRenderer();
        renderA.setHorizontalAlignment(SwingConstants.CENTER);
        TorreA.getColumnModel().getColumn(0).setCellRenderer(renderA);
        
        DefaultTableCellRenderer renderB = new DefaultTableCellRenderer();
        renderB.setHorizontalAlignment(SwingConstants.CENTER);
        TorreB.getColumnModel().getColumn(0).setCellRenderer(renderB);
        
        DefaultTableCellRenderer renderC = new DefaultTableCellRenderer();
        renderC.setHorizontalAlignment(SwingConstants.CENTER);
        TorreC.getColumnModel().getColumn(0).setCellRenderer(renderC);
    }
    
    private void Limpiar(){
        ContNumMov = 0;
        NumMinMov = 0;
        
        cbNumDiscos.setSelectedItem(String.valueOf(Objetivo));
    }
    
    private void PresentarCantMov(){
        ContNumMov ++;
        lblNumMov.setText(String.valueOf(ContNumMov));
        
    }
    
    private void Reiniciar(){
        try{
            if(!lblMinMov.getText().equals("")){
                Limpiar();
                Iniciar();
                        
            }
            
        }catch(Exception E){
            System.out.println("Error: " + E.getMessage() );
        
    }
    }
    
    
    private void Iniciar(){
        try{
        PilaTorreA = new Pila();
        PilaTorreB = new Pila();
        PilaTorreC = new Pila();
        
        Objetivo = Integer.parseInt(cbNumDiscos.getSelectedItem().toString());
        
        NumMinMov = Math.pow(2, Objetivo) - 1;
        
        lblNumMov.setText(String.valueOf(ContNumMov));
        lblMinMov.setText(String.valueOf(String.format("%.0f", NumMinMov)));
        
        for(int x = Objetivo; x >= 1; x--){
            Nodo Plataforma = new Nodo();
            
            String Disco = "";
            
            for(int y = x; y  > 0; y--){
                Disco += "#";
            }
            
            Plataforma.setDato(Disco);
            
            PilaTorreA.Push(Plataforma);
        }
        
        PresentarTorreA();
        PresentarTorreB();
        PresentarTorreC();
        }catch(Exception E){
            System.out.println("Error: " + E.getMessage() );
        }
    }
    
    private void PresentarTorreA(){
        ((DefaultTableModel)TorreA.getModel()).setRowCount(0);
        
        ModeloTablaTorreA.setRowCount(10);
        
        Nodo K;
        
        int RowDisco = (10 - PilaTorreA.getContNodo());
        
        if(PilaTorreA.getContNodo() > 0){
            for(K = PilaTorreA.getCabeza(); K.getAbajo() != null; K = K.getAbajo()){
                String[] VectorNormal = {K.getDato()};
                
                ModeloTablaTorreA.insertRow(RowDisco, VectorNormal);
                RowDisco++;

                }
                if(K.getAbajo() == null){
                    String[] VectorNormal = {K.getDato()};
                    ModeloTablaTorreA.insertRow(RowDisco, VectorNormal);

                }
            }
            TorreA.setModel(ModeloTablaTorreA);
            ModeloTablaTorreA.setRowCount(10);
        }
    
    private void PresentarTorreB(){
        ((DefaultTableModel)TorreB.getModel()).setRowCount(0);
        
        ModeloTablaTorreB.setRowCount(10);
        
        Nodo K;
        
        int RowDisco = (10 - PilaTorreB.getContNodo());
        
        if(PilaTorreB.getContNodo() > 0){
            for(K = PilaTorreB.getCabeza(); K.getAbajo() != null; K = K.getAbajo()){
                String[] VectorNormal = {K.getDato()};
                
                ModeloTablaTorreB.insertRow(RowDisco, VectorNormal);
                RowDisco++;

                }
                if(K.getAbajo() == null){
                    String[] VectorNormal = {K.getDato()};
                    ModeloTablaTorreB.insertRow(RowDisco, VectorNormal);

                }
            }
            TorreB.setModel(ModeloTablaTorreB);
            ModeloTablaTorreB.setRowCount(10);
        }
    
    private void PresentarTorreC(){
        ((DefaultTableModel)TorreC.getModel()).setRowCount(0);
        
        ModeloTablaTorreC.setRowCount(10);
        
        Nodo K;
        
        int RowDisco = (10 - PilaTorreC.getContNodo());
        
        if(PilaTorreC.getContNodo() > 0){
            for(K = PilaTorreC.getCabeza(); K.getAbajo() != null; K = K.getAbajo()){
                String[] VectorNormal = {K.getDato()};
                
                ModeloTablaTorreC.insertRow(RowDisco, VectorNormal);
                RowDisco++;

                }
                if(K.getAbajo() == null){
                    String[] VectorNormal = {K.getDato()};
                    ModeloTablaTorreC.insertRow(RowDisco, VectorNormal);

                }
            }
            TorreC.setModel(ModeloTablaTorreC);
            ModeloTablaTorreC.setRowCount(10);
        }
    
    

 
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        TorreB = new javax.swing.JTable();
        jScrollPane2 = new javax.swing.JScrollPane();
        TorreC = new javax.swing.JTable();
        jScrollPane3 = new javax.swing.JScrollPane();
        TorreA = new javax.swing.JTable();
        btnB_A = new javax.swing.JButton();
        btnC_A = new javax.swing.JButton();
        btnA_C = new javax.swing.JButton();
        btnB_C = new javax.swing.JButton();
        btnA_B = new javax.swing.JButton();
        btnC_B = new javax.swing.JButton();
        cbNumDiscos = new javax.swing.JComboBox<>();
        lblNumMov = new javax.swing.JLabel();
        lblMinMov = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        btnReiniciar = new javax.swing.JButton();
        btnResolver = new javax.swing.JButton();
        btnIniciar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(146, 101, 204));

        TorreB.setBackground(new java.awt.Color(255, 255, 255));
        TorreB.setForeground(new java.awt.Color(0, 0, 0));
        TorreB.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Torre B"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        TorreB.setAutoscrolls(false);
        TorreB.setFocusable(false);
        TorreB.setRowSelectionAllowed(false);
        jScrollPane1.setViewportView(TorreB);
        if (TorreB.getColumnModel().getColumnCount() > 0) {
            TorreB.getColumnModel().getColumn(0).setResizable(false);
        }

        TorreC.setBackground(new java.awt.Color(255, 255, 255));
        TorreC.setForeground(new java.awt.Color(0, 0, 0));
        TorreC.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Torre C"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        TorreC.setAutoscrolls(false);
        TorreC.setFocusable(false);
        TorreC.setRowSelectionAllowed(false);
        jScrollPane2.setViewportView(TorreC);
        if (TorreC.getColumnModel().getColumnCount() > 0) {
            TorreC.getColumnModel().getColumn(0).setResizable(false);
        }

        TorreA.setBackground(new java.awt.Color(255, 255, 255));
        TorreA.setForeground(new java.awt.Color(0, 0, 0));
        TorreA.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Torre A"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        TorreA.setAutoscrolls(false);
        TorreA.setFocusable(false);
        TorreA.setRowSelectionAllowed(false);
        jScrollPane3.setViewportView(TorreA);
        if (TorreA.getColumnModel().getColumnCount() > 0) {
            TorreA.getColumnModel().getColumn(0).setResizable(false);
        }

        btnB_A.setBackground(new java.awt.Color(237, 237, 237));
        btnB_A.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnB_A.setForeground(new java.awt.Color(24, 45, 161));
        btnB_A.setText("A");
        btnB_A.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnB_AActionPerformed(evt);
            }
        });

        btnC_A.setBackground(new java.awt.Color(237, 237, 237));
        btnC_A.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnC_A.setForeground(new java.awt.Color(24, 45, 161));
        btnC_A.setText("A");
        btnC_A.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnC_AActionPerformed(evt);
            }
        });

        btnA_C.setBackground(new java.awt.Color(237, 237, 237));
        btnA_C.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnA_C.setForeground(new java.awt.Color(24, 45, 161));
        btnA_C.setText("C");
        btnA_C.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnA_CActionPerformed(evt);
            }
        });

        btnB_C.setBackground(new java.awt.Color(237, 237, 237));
        btnB_C.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnB_C.setForeground(new java.awt.Color(24, 45, 161));
        btnB_C.setText("C");
        btnB_C.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnB_CActionPerformed(evt);
            }
        });

        btnA_B.setBackground(new java.awt.Color(237, 237, 237));
        btnA_B.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnA_B.setForeground(new java.awt.Color(24, 45, 161));
        btnA_B.setText("B");
        btnA_B.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnA_BActionPerformed(evt);
            }
        });

        btnC_B.setBackground(new java.awt.Color(237, 237, 237));
        btnC_B.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        btnC_B.setForeground(new java.awt.Color(24, 45, 161));
        btnC_B.setText("B");
        btnC_B.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnC_BActionPerformed(evt);
            }
        });

        cbNumDiscos.setBackground(new java.awt.Color(255, 255, 255));
        cbNumDiscos.setForeground(new java.awt.Color(0, 0, 0));
        cbNumDiscos.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "3", "4", "5", "6", "7", "8", "9", "10", " " }));

        lblNumMov.setBackground(new java.awt.Color(255, 255, 255));
        lblNumMov.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblNumMov.setForeground(new java.awt.Color(204, 0, 51));
        lblNumMov.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblNumMov.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        lblMinMov.setBackground(new java.awt.Color(255, 255, 255));
        lblMinMov.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblMinMov.setForeground(new java.awt.Color(0, 0, 0));
        lblMinMov.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblMinMov.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(0, 0, 0));
        jLabel3.setText("Numero  Min de mov:");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(0, 0, 0));
        jLabel4.setText("Numero de Movimientos");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(0, 0, 0));
        jLabel5.setText("Numero de Discos");

        btnReiniciar.setBackground(new java.awt.Color(16, 61, 99));
        btnReiniciar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnReiniciar.setForeground(new java.awt.Color(79, 207, 255));
        btnReiniciar.setText("Reiniciar");
        btnReiniciar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnReiniciarActionPerformed(evt);
            }
        });

        btnResolver.setBackground(new java.awt.Color(196, 82, 134));
        btnResolver.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnResolver.setForeground(new java.awt.Color(219, 173, 195));
        btnResolver.setText("Resolver");
        btnResolver.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnResolverActionPerformed(evt);
            }
        });

        btnIniciar.setBackground(new java.awt.Color(30, 79, 12));
        btnIniciar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnIniciar.setForeground(new java.awt.Color(0, 255, 25));
        btnIniciar.setText("Iniciar");
        btnIniciar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnIniciarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(59, 59, 59)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 167, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addComponent(btnA_B, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btnA_C, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(23, 23, 23)))
                        .addGap(44, 44, 44)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 167, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(17, 17, 17)
                                .addComponent(btnB_A, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btnB_C, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(44, 44, 44)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(16, 16, 16)
                                .addComponent(btnC_A, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btnC_B, javax.swing.GroupLayout.PREFERRED_SIZE, 57, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 167, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(25, 25, 25)
                        .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cbNumDiscos, javax.swing.GroupLayout.PREFERRED_SIZE, 360, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(47, 47, 47)
                                .addComponent(btnIniciar, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addGroup(jPanel1Layout.createSequentialGroup()
                                    .addGap(18, 18, 18)
                                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 169, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGroup(jPanel1Layout.createSequentialGroup()
                                    .addContainerGap()
                                    .addComponent(jLabel4))))
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lblNumMov, javax.swing.GroupLayout.PREFERRED_SIZE, 262, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblMinMov, javax.swing.GroupLayout.PREFERRED_SIZE, 262, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(70, 70, 70)
                                .addComponent(btnReiniciar, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(54, 54, 54)
                                .addComponent(btnResolver, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap(54, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(52, 52, 52)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 202, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 202, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 202, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(36, 36, 36)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btnB_A, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnC_A, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnB_C, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnC_B, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btnA_B, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnA_C, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(53, 53, 53)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cbNumDiscos, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel5))
                .addGap(49, 49, 49)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblMinMov, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3))
                .addGap(27, 27, 27)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(lblNumMov, javax.swing.GroupLayout.PREFERRED_SIZE, 24, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 64, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnReiniciar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnResolver, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnIniciar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    
    private void MoverDeB_A(){
        try{
            if(PilaTorreB.getContNodo() > 0){
                Nodo Plataforma = new Nodo();
                
                Plataforma.setDato(PilaTorreB.Peek());
                
                if(PilaTorreA.getContNodo() > 0){
                    if(Plataforma.getDato().compareTo(PilaTorreA.Peek())> 0){
                        return;
                    }
                }
                PilaTorreB.Pop();
                PilaTorreA.Push(Plataforma);
                
                PresentarTorreB();
                PresentarTorreA();
                PresentarCantMov();
                
            }
            
        }catch(Exception E){
            System.out.println("Error: " + E.getMessage() );
        }
    }
    
    private void btnB_AActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnB_AActionPerformed
        MoverDeB_A();
    }//GEN-LAST:event_btnB_AActionPerformed

    
    private void btnIniciarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIniciarActionPerformed
        ContNumMov = 0;
        Iniciar();        
    }//GEN-LAST:event_btnIniciarActionPerformed

    private void btnReiniciarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReiniciarActionPerformed
        Reiniciar();
    }//GEN-LAST:event_btnReiniciarActionPerformed
    
    private void MoverDeA_B(){
        try{
            if(PilaTorreA.getContNodo() > 0){
                Nodo Plataforma = new Nodo();
                
                Plataforma.setDato(PilaTorreA.Peek());
                
                if(PilaTorreB.getContNodo() > 0){
                    if(Plataforma.getDato().compareTo(PilaTorreB.Peek())> 0){
                        return;
                    }
                }
                PilaTorreA.Pop();
                PilaTorreB.Push(Plataforma);
                
                PresentarTorreA();
                PresentarTorreB();
                PresentarCantMov();
                
            }
            
        }catch(Exception E){
            System.out.println("Error: " + E.getMessage() );
        }
    }
    
    
    private void btnA_BActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnA_BActionPerformed
        MoverDeA_B();
    }//GEN-LAST:event_btnA_BActionPerformed

    private void MoverDeA_C(){
        try{
            if(PilaTorreA.getContNodo() > 0){
                Nodo Plataforma = new Nodo();
                
                Plataforma.setDato(PilaTorreA.Peek());
                
                if(PilaTorreC.getContNodo() > 0){
                    if(Plataforma.getDato().compareTo(PilaTorreC.Peek())> 0){
                        return;
                    }
                }
                PilaTorreA.Pop();
                PilaTorreC.Push(Plataforma);
                
                PresentarTorreA();
                PresentarTorreC();
                PresentarCantMov();
                
                if(PilaTorreC.getContNodo() == Objetivo && ContNumMov == NumMinMov){
                    JOptionPane.showMessageDialog(null, "Felicidades has alcanzado el objetivo de minimo de movimientos\n\nIntenta con otro nivel de dificultad","Felicitaciones", JOptionPane.WARNING_MESSAGE);
                }else if(PilaTorreC.getContNodo() == Objetivo && ContNumMov != NumMinMov){
                    JOptionPane.showMessageDialog(null, "Felicidades lo has resuelto\n\nIntenta superar el objetivo minimo de movimientos","Felicitaciones", JOptionPane.INFORMATION_MESSAGE);
                }
                
            }
            
        }catch(Exception E){
            System.out.println("Error: " + E.getMessage() );
        }
    }
    
    
    private void btnA_CActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnA_CActionPerformed
        MoverDeA_C();
    }//GEN-LAST:event_btnA_CActionPerformed

    private void MoverDeB_C(){
        try{
            if(PilaTorreB.getContNodo() > 0){
                Nodo Plataforma = new Nodo();
                
                Plataforma.setDato(PilaTorreB.Peek());
                
                if(PilaTorreC.getContNodo() > 0){
                    if(Plataforma.getDato().compareTo(PilaTorreC.Peek())> 0){
                        return;
                    }
                }
                PilaTorreB.Pop();
                PilaTorreC.Push(Plataforma);
                
                PresentarTorreB();
                PresentarTorreC();
                PresentarCantMov();
                
                if(PilaTorreC.getContNodo() == Objetivo && ContNumMov == NumMinMov){
                    JOptionPane.showMessageDialog(null, "Felicidades has alcanzado el objetivo de minimo de movimientos\n\nIntenta con otro nivel de dificultad","Felicitaciones", JOptionPane.WARNING_MESSAGE);
                }else if(PilaTorreC.getContNodo() == Objetivo && ContNumMov != NumMinMov){
                    JOptionPane.showMessageDialog(null, "Felicidades lo has resuelto\n\nIntenta superar el objetivo minimo de movimientos","Felicitaciones", JOptionPane.INFORMATION_MESSAGE);
                }
                
            }
            
        }catch(Exception E){
            System.out.println("Error: " + E.getMessage() );
        }
    }
    
    
    private void btnB_CActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnB_CActionPerformed
        MoverDeB_C();
    }//GEN-LAST:event_btnB_CActionPerformed

    private void MoverDeC_A(){
         try{
            if(PilaTorreC.getContNodo() > 0){
                Nodo Plataforma = new Nodo();
                
                Plataforma.setDato(PilaTorreC.Peek());
                
                if(PilaTorreA.getContNodo() > 0){
                    if(Plataforma.getDato().compareTo(PilaTorreA.Peek())> 0){
                        return;
                    }
                }
                PilaTorreC.Pop();
                PilaTorreA.Push(Plataforma);
                
                PresentarTorreC();
                PresentarTorreA();
                PresentarCantMov();
                
            }
            
        }catch(Exception E){
            System.out.println("Error: " + E.getMessage() );
        }
    }
    
    
    private void btnC_AActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnC_AActionPerformed
        MoverDeC_A();
    }//GEN-LAST:event_btnC_AActionPerformed

    private void MoverDeC_B(){
         try{
            if(PilaTorreC.getContNodo() > 0){
                Nodo Plataforma = new Nodo();
                
                Plataforma.setDato(PilaTorreC.Peek());
                
                if(PilaTorreB.getContNodo() > 0){
                    if(Plataforma.getDato().compareTo(PilaTorreB.Peek())> 0){
                        return;
                    }
                }
                PilaTorreC.Pop();
                PilaTorreB.Push(Plataforma);
                
                PresentarTorreC();
                PresentarTorreB();
                PresentarCantMov();
                
            }
            
        }catch(Exception E){
            System.out.println("Error: " + E.getMessage() );
        }
    }
    
    
    private void btnC_BActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnC_BActionPerformed
        MoverDeC_B();
    }//GEN-LAST:event_btnC_BActionPerformed

    boolean stop = false;
    
    private void MoverPlataforma(Pila Origen, Pila Destino){
        if(stop == false){
            Nodo Plataforma = new Nodo();
            
            Plataforma.setDato(Origen.Peek());
            
            Origen.Pop();
            
            Destino.Push(Plataforma);
            
            PresentarTorreA();
            PresentarTorreB();
            PresentarTorreC();
            PresentarCantMov();
            
            JOptionPane pane = new JOptionPane("Paso # "+ lblNumMov.getText()+"\n\n¿Continuar?", JOptionPane.QUESTION_MESSAGE, JOptionPane.YES_NO_OPTION );
            
            JDialog dialog = pane.createDialog("Numero de pasos");
            
            dialog.setLocation(600, 400);
            
            dialog.setVisible(true);
            
            int opt = (int) pane.getValue();
            
            if(opt == JOptionPane.NO_OPTION){
                stop = true;
            }
        }
    }
    
    private void ResolverHanoiRecursivo(int n, Pila Origen, Pila Auxiliar, Pila Destino){
        if(n == 1){
            MoverPlataforma(Origen, Destino);
        }else{
            ResolverHanoiRecursivo(n-1, Origen, Destino, Auxiliar);
            
            MoverPlataforma(Origen, Destino);
            
            ResolverHanoiRecursivo(n-1, Auxiliar, Origen, Destino);
        }
    }
    
    private void btnResolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResolverActionPerformed
        if(!lblMinMov.getText().equals("") && PilaTorreC.getContNodo() != Objetivo){
            Reiniciar();
            stop = false;
            
            ResolverHanoiRecursivo(Objetivo, PilaTorreA, PilaTorreB, PilaTorreC);
        }
    }//GEN-LAST:event_btnResolverActionPerformed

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
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(VentanaPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(VentanaPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(VentanaPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(VentanaPrincipal.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new VentanaPrincipal().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable TorreA;
    private javax.swing.JTable TorreB;
    private javax.swing.JTable TorreC;
    private javax.swing.JButton btnA_B;
    private javax.swing.JButton btnA_C;
    private javax.swing.JButton btnB_A;
    private javax.swing.JButton btnB_C;
    private javax.swing.JButton btnC_A;
    private javax.swing.JButton btnC_B;
    private javax.swing.JButton btnIniciar;
    private javax.swing.JButton btnReiniciar;
    private javax.swing.JButton btnResolver;
    private javax.swing.JComboBox<String> cbNumDiscos;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JLabel lblMinMov;
    private javax.swing.JLabel lblNumMov;
    // End of variables declaration//GEN-END:variables
}
