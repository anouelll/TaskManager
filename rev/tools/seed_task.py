import requests

URL = 'http://localhost:8088/tasks'



for i in range(1, 21): 
    payload = {
        "title": "Task" + str(i),
        "done": False
    }
    response = requests.post(URL, json=payload)    
    print(response.status_code, payload)
    
