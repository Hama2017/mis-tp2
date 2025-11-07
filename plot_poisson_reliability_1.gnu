set terminal png size 1000,800
set output 'poisson_reliability_1.png'
set title 'Processus de Poisson - Fiabilité = 1 (expérience unique)'
set xlabel 'Temps (y)'
set ylabel 'Nombre cumulé d\'arrivées (x)'
set grid
set key left top

plot 'poisson_curves_lambda_0,1_reliability_1.dat' using 1:2 with steps lw 2 title 'lambda = 0.1', 'poisson_curves_lambda_0,5_reliability_1.dat' using 1:2 with steps lw 2 title 'lambda = 0.5', 'poisson_curves_lambda_1,0_reliability_1.dat' using 1:2 with steps lw 2 title 'lambda = 1.0', 'poisson_curves_lambda_1,5_reliability_1.dat' using 1:2 with steps lw 2 title 'lambda = 1.5'
