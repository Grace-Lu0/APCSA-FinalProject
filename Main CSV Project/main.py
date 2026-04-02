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

#1 Lowest: mathematics and computer science, military technoologies, botany, soil sciences, educational administration and supervision

#Highest: Nuclear


#2 Lowest: Computers & Mathematics, Industrial Arts & Consumer Services, Biology and Life Science, Agriculture & Natural Resources, Education

#Highest: Engineering

#3 early childhood education

#4 PHYSICAL FITNESS PARKS RECREATION AND LEISURE

#5 COSMETOLOGY SERVICES AND CULINARY ARTS,
#MATHEMATICS TEACHER EDUCATION

file = open("elements-by-episode.csv")
reader = csv.reader(file)
elements = []
element_num = 0 
for row in reader:
  elements.append(row)
  element_num += 1

print(f"Number of elements is {element_num}")
print(elements[0])

for i, element in enumerate(elements[0]):
  print(f"{element} is in column {i + 1}")

num_of_mountains = 0
for row in elements:
  if row[40] == "1":
    num_of_mountains += 1

print(f"number of paintings with mountains is {num_of_mountains}")
num_of_no_clouds = 0
for row in elements:
  if row[15] == "0":
    num_of_no_clouds += 1

print(num_of_no_clouds)
num_of_clouds_cabin = 0
for row in elements:
  if row[15] == "1" and row[10] == "1":
    num_of_clouds_cabin += 1

print(num_of_clouds_cabin)
counter = 0
list_of_six = []
for row in elements:
  for i in row:
    if i == "1":
      counter += 1

  if counter == 6:
    list_of_six.append(row[1])
  counter = 0

print(list_of_six)

