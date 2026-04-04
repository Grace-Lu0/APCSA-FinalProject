import pandas as pd

data = pd.read_csv("candy-data.csv")

nougat = data.nougat

winpercent = data.winpercent

caramel = data.caramel
competitor = data.competitorname
total_candies = len(competitor)

highest_candy = 0
index = 0
for i, candy in enumerate(winpercent):
  if candy > highest_candy:
    highest_candy = candy
    index = i

print(f"the candy that won is {competitor[index]}")   
total_winpercent = 0
caramel_candy = 0
for i, candy in enumerate(caramel):
  if candy == 1:
    total_winpercent += winpercent[i]
    caramel_candy += 1

average_caramel = total_winpercent/caramel_candy
print(total_winpercent)

total_winpercent_nougat = 0
nougat_candy = 0
for i, candy in enumerate(nougat):
  if candy == 1:
    total_winpercent_nougat += winpercent[i]
    nougat_candy += 1

average_nougat = total_winpercent_nougat/nougat_candy
print(total_winpercent_nougat)
print("Caramel is more popular on average.")
chocolate = data.chocolate
chocolate_candy = 0
total_candy = len(chocolate)
for candy in chocolate:
  if candy == 1:
    chocolate_candy += 1

chocolate_average = (chocolate_candy/total_candy) *100
print(chocolate_average)

import csv

f = open("candy-data.csv")
reader = csv.reader(f)
rows = []
for row in reader:
  rows.append(row)
ingredients = 0
for row in rows:
  for data in row:
    if data == "1":
      
      ingredients += 1
print(ingredients)
print(total_candies)
print(f"Average ingredients for each candy is {ingredients/total_candies}")

nochocowinpercent = 0
nochococandy = 0
for i, candy in enumerate(chocolate):
  if candy == 0:
    nochocowinpercent += winpercent[i]
    nochococandy += 1

print(f"Average win percent of candy without chocos is {nochocowinpercent/nochococandy}")
