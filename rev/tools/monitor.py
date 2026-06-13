import requests
import time
import logging


URL = 'http://localhost:8088/actuator/health'
logging.basicConfig(level=logging.INFO, format='%(asctime)s - %(levelname)s - %(message)s')

while True:
    try:
        r = requests.get(URL, timeout=5)
        data = r.json()
        status = data['status']
        if status == 'UP':
            logging.info('Service is UP')
        else:
            logging.warning('Service is DOWN')
    except Exception as e:
        logging.error(f'An error occurred: {e}')
        logging.error('Service is DOWN')
    time.sleep(5)
