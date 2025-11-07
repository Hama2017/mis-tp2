set terminal png size 800,600
set output 'exponential_curves.png'
set title 'Loi Exponentielle - Courbes pour différentes valeurs de lambda'
set xlabel 'y'
set ylabel 'x'
set grid
set key left top

plot 'exponential_curve_lambda_0,5.dat' using 1:2 with linespoints title 'lambda = 0.5', 'exponential_curve_lambda_1,0.dat' using 1:2 with linespoints title 'lambda = 1.0', 'exponential_curve_lambda_1,5.dat' using 1:2 with linespoints title 'lambda = 1.5'
