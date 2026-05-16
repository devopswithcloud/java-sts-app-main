## Connect to mysql-0 primary
```bash
kubectl exec -it mysql-1 -- mysql -uroot -pPASSWORD_OF_USER
```
## Verify from terminal
```
kubectl exec mysql-0 -- mysql -uroot -p***** -e "SELECT * FROM appdb.users;"
kubectl exec mysql-1 -- mysql -uroot -p***** -e "SELECT * FROM appdb.users;"
kubectl exec mysql-2 -- mysql -uroot -p***** -e "SELECT * FROM appdb.users;"
```
