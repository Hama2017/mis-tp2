set terminal png size 1200,800
set output 'exponential_histograms.png'
set multiplot layout 2,2
set style fill solid 0.5
set boxwidth 0.8
set grid

set title 'lambda = 0.5'
set xlabel 'Valeur de la loi exponentielle'
set ylabel 'Densité'
plot 'exponential_histogram_lambda_0,5.dat' using 1:2 with boxes notitle

set title 'lambda = 1.0'
set xlabel 'Valeur de la loi exponentielle'
set ylabel 'Densité'
plot 'exponential_histogram_lambda_1,0.dat' using 1:2 with boxes notitle

set title 'lambda = 1.5'
set xlabel 'Valeur de la loi exponentielle'
set ylabel 'Densité'
plot 'exponential_histogram_lambda_1,5.dat' using 1:2 with boxes notitle

set title 'Comparaison des trois valeurs de lambda'
set xlabel 'Valeur de la loi exponentielle'
set ylabel 'Densité'
set key right top
plot 'exponential_histogram_lambda_0,5.dat' using 1:2 with lines lw 2 title 'lambda = 0.5', 'exponential_histogram_lambda_1,0.dat' using 1:2 with lines lw 2 title 'lambda = 1.0', 'exponential_histogram_lambda_1,5.dat' using 1:2 with lines lw 2 title 'lambda = 1.5'

unset multiplot
