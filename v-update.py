import requests

r = requests.get('https://fabricmc.net')
print(r.text)