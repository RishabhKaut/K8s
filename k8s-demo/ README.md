# Employee Service — Kubernetes Assignment

A Spring Boot microservice connected to a MySQL database, fully containerized and deployed on Google Kubernetes Engine (GCP).

---

## Links

| Resource | URL |
|---|---|
| **Source Code Repository** | https://github.com/YOUR_USERNAME/k8s-student-service |
| **Docker Hub Image** | https://hub.docker.com/r/rishabhkaut/k8s-demo-app |
| **Live API (Ingress)** | http://YOUR_EXTERNAL_IP/employees |
| **Health Check** | http://YOUR_EXTERNAL_IP/actuator/health |

---

## API Endpoints

| Method | Endpoint           | Description                        |
|---|--------------------|------------------------------------|
| GET | `/employees`       | Fetch all employee details from DB |
| GET | `/actuator/health` | Health check (used by K8s probes)  |

---

## Architecture

```
Internet → GCP Load Balancer → Ingress → api-service (ClusterIP)
                                              ↓
                                    k8s-demo pods (4–10, HPA)
                                              ↓
                                    mysql-service (ClusterIP, internal only)
                                              ↓
                                        mysql pod
                                              ↓
                                    PersistentVolume (GCP Disk)
```

---

## Repository Structure

```
├── src/                          # Spring Boot source code
├── k8s/
│   ├── namespace.yaml         # Namespace: k8s-assignment
│   ├── api-configmap.yaml         # DB host, port, name (no passwords)
│   ├── mysql-secret.yaml            # DB password (base64 encoded)
│   ├── mysql-pvc.yaml      # PersistentVolume + PersistentVolumeClaim
│   ├── mysql-statefulset.yaml             # MySQL Deployment 
│   ├── mysql-service.yaml             # ClusterIP Service 
│   ├── api-deployment.yaml  # App Deployment 
│   ├── api-service.yaml  # App Deployment + ClusterIP Service
│   ├── api-hpa.yaml               # HorizontalPodAutoscaler (4–10 pods)
│   └── ingress.yaml           # GKE Ingress (external access)
├── Dockerfile                    # Docker build
└── README.md
```

---

## How to Deploy

```bash
# 1. Apply manifests in order
kubectl apply -f namespace.yaml
kubectl apply -f mysql-secret.yaml
kubectl apply -f mysql-configmap.yaml
kubectl apply -f mysql-pvc.yaml
kubectl apply -f mysql-service.yaml
kubectl apply -f mysql-statefulset.yaml
kubectl apply -f api-configmap.yaml
kubectl apply -f api-deployment.yaml
kubectl apply -f api-service.yaml
kubectl apply -f api-hpa.yaml
kubectl apply -f ingress.yaml

# 2. Get external IP
kubectl get ingress -n k8s-assignment

# 3. Test API
curl http://EXTERNAL_IP/employees
```

