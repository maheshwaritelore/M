# //Client.py

import requests

data = {
    'a': 10,
    'b': 20
}

response = requests.post(
    'http://localhost:5000/add',
    json=data
)

result = response.json()

print("Addition Result =", result['result'])



# python3 --version
# pip3 install flask requests
 

# Terminal 1
# python3 Serevr.py

# terminal 2
# python3 Client.py

 