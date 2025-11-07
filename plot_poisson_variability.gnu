set terminal png size 1000,800
set output 'poisson_variability.png'
set title 'Variabilité du processus de Poisson (lambda = 0.1)'
set xlabel 'Temps (y)'
set ylabel 'Nombre cumulé d\'arrivées (x)'
set grid
set key left top

plot 'poisson_curves_lambda_0_1_reliability_1_multi.dat' index 0 using 1:2 with steps lw 2 title 'Expérience 1', 'poisson_curves_lambda_0_1_reliability_1_multi.dat' index 1 using 1:2 with steps lw 2 title 'Expérience 2', 'poisson_curves_lambda_0_1_reliability_1_multi.dat' index 2 using 1:2 with steps lw 2 title 'Expérience 3'
