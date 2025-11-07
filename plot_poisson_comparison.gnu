set terminal png size 1600,1200
set output 'poisson_comparison.png'
set multiplot layout 2,2
set grid

set title 'lambda = 0.1 - Comparaison fiabilites'
set xlabel 'Temps (y)'
set ylabel 'Nombre cumule d arrivees (x)'
set key left top
plot 'poisson_curves_lambda_0,1_reliability_1_multi.dat' index 0 using 1:2 with steps lw 1 title 'Fiabilité=1 (exp 1)', 'poisson_curves_lambda_0,1_reliability_1_multi.dat' index 1 using 1:2 with steps lw 1 title 'Fiabilité=1 (exp 2)', 'poisson_curves_lambda_0,1_reliability_100000.dat' using 1:2 with steps lw 3 title 'Fiabilité=100000'

set title 'lambda = 0.5 - Comparaison fiabilites'
set xlabel 'Temps (y)'
set ylabel 'Nombre cumule d arrivees (x)'
set key left top
plot 'poisson_curves_lambda_0,5_reliability_1_multi.dat' index 0 using 1:2 with steps lw 1 title 'Fiabilité=1 (exp 1)', 'poisson_curves_lambda_0,5_reliability_1_multi.dat' index 1 using 1:2 with steps lw 1 title 'Fiabilité=1 (exp 2)', 'poisson_curves_lambda_0,5_reliability_100000.dat' using 1:2 with steps lw 3 title 'Fiabilité=100000'

set title 'lambda = 1.0 - Comparaison fiabilites'
set xlabel 'Temps (y)'
set ylabel 'Nombre cumule d arrivees (x)'
set key left top
plot 'poisson_curves_lambda_1,0_reliability_1_multi.dat' index 0 using 1:2 with steps lw 1 title 'Fiabilité=1 (exp 1)', 'poisson_curves_lambda_1,0_reliability_1_multi.dat' index 1 using 1:2 with steps lw 1 title 'Fiabilité=1 (exp 2)', 'poisson_curves_lambda_1,0_reliability_100000.dat' using 1:2 with steps lw 3 title 'Fiabilité=100000'

set title 'lambda = 1.5 - Comparaison fiabilites'
set xlabel 'Temps (y)'
set ylabel 'Nombre cumule d arrivees (x)'
set key left top
plot 'poisson_curves_lambda_1,5_reliability_1_multi.dat' index 0 using 1:2 with steps lw 1 title 'Fiabilité=1 (exp 1)', 'poisson_curves_lambda_1,5_reliability_1_multi.dat' index 1 using 1:2 with steps lw 1 title 'Fiabilité=1 (exp 2)', 'poisson_curves_lambda_1,5_reliability_100000.dat' using 1:2 with steps lw 3 title 'Fiabilité=100000'

unset multiplot
