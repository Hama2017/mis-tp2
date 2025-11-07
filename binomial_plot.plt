# ----------------------------------------------------
# 1. Configuration Générale
# ----------------------------------------------------
set xlabel "Nombre de Succès (k)"
set ylabel "Probabilité P(X=k)"
set title "Distribution Binomiale en fonction de la Probabilité p"
set grid

# ----------------------------------------------------
# 2. Commande de Traçage Manuelle (Utilise des points dans les noms et titres)
# ----------------------------------------------------

plot 'binomial_p_0.0.dat' using 1:2 with linespoints lc 1 pt 1 title 'p = 0.0', \
     'binomial_p_0.1.dat' using 1:2 with linespoints lc 2 pt 2 title 'p = 0.1', \
     'binomial_p_0.2.dat' using 1:2 with linespoints lc 3 pt 3 title 'p = 0.2', \
     'binomial_p_0.3.dat' using 1:2 with linespoints lc 4 pt 4 title 'p = 0.3', \
     'binomial_p_0.4.dat' using 1:2 with linespoints lc 5 pt 5 title 'p = 0.4', \
     'binomial_p_0.5.dat' using 1:2 with linespoints lc 6 pt 6 title 'p = 0.5', \
     'binomial_p_0.6.dat' using 1:2 with linespoints lc 7 pt 7 title 'p = 0.6', \
     'binomial_p_0.7.dat' using 1:2 with linespoints lc 8 pt 8 title 'p = 0.7', \
     'binomial_p_0.8.dat' using 1:2 with linespoints lc 9 pt 9 title 'p = 0.8', \
     'binomial_p_0.9.dat' using 1:2 with linespoints lc 10 pt 10 title 'p = 0.9', \
     'binomial_p_1.0.dat' using 1:2 with linespoints lc 11 pt 11 title 'p = 1.0'