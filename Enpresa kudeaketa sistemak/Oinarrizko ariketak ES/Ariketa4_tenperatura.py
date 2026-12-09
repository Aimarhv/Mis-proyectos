
# tenperatura eskatu celsiusetan
celsius = float(input("Idatzi tenperatura Celsius graduetan: ").replace(",", "."))

# formula: F = 1.8 * C + 32 (python-en puntua erabili behar da, ez koma)
fahrenheit = 1.8 * celsius + 32

print(celsius, "ºC =", round(fahrenheit, 2), "ºF")