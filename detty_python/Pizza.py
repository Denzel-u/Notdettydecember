people = int(input("Enter number of people: "))
pizza_type = input("Enter pizza type: ").lower()

slices_per_box = 0
price_per_box = 0

if pizza_type == "sapa size":
    slices_per_box = 4
    price_per_box = 2500
elif pizza_type == "small money":
    slices_per_box = 6
    price_per_box = 2900
elif pizza_type == "big boys":
    slices_per_box = 8
    price_per_box = 4000
elif pizza_type == "odogwu":
    slices_per_box = 12
    price_per_box = 5200
else:
    print("Invalid pizza type")
    exit()

boxes = (people + slices_per_box - 1) // slices_per_box
total_slices = boxes * slices_per_box
leftover = total_slices - people
total_price = boxes * price_per_box

print("Number of boxes:", boxes)
print("Leftover slices:", leftover)
print("Total price:", total_price)
