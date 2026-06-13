import datetime
import json

import requests
import pathlib

data = requests.get('http://localhost:8088/tasks').json()

pathlib.Path("backups").mkdir(exist_ok=True)

date = datetime.now().strftime("%Y-%m-%d")
backup_file = pathlib.Path("backups") / f"tasks_{date}.json"

with open(backup_file, 'w') as f:
    json.dump(data,f, indent=2)

print(f"Backup saved to {backup_file}")