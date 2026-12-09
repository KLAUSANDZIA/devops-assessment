devops-assessment

# DevOps Assessment
===

# 

# This repository contains my implementation of an end-to-end CI/CD and GitOps workflow for a Spring Boot application.

# 

# I started with a basic Java application and worked on automating its build, testing, containerization and deployment. The application is packaged using Docker, deployed on Kubernetes and managed through ArgoCD.

# 

# \## What this project includes

# 

# \- A Spring Boot application built with Java 17 and Maven.

# \- A Dockerfile to build and run the application as a container.

# \- GitHub Actions workflow for automated testing and Docker image publishing.

# \- Kubernetes deployment with two replicas and a NodePort service.

# \- ArgoCD configuration to synchronize Kubernetes manifests from GitHub.

# 

# \## Tools used

# 

# Java 17, Spring Boot, Maven, Docker, Docker Hub, GitHub Actions, Kubernetes, Minikube and ArgoCD.

# 

# \## Project structure

# 

# ```text

# devops-assessment/

# ├── src/                     # Spring Boot application

# ├── .github/workflows/       # GitHub Actions pipeline

# ├── k8s/                     # Kubernetes deployment and service

# ├── argocd/                  # ArgoCD application configuration

# ├── Dockerfile

# ├── .dockerignore

# ├── .gitignore

# ├── pom.xml

# └── README.md

# ```

# 

# \## Running the application locally

# 

# Clone the repository:

# 

# ```bash

# git clone https://github.com/KLAUSANDZIA/devops-assessment.git

# cd devops-assessment

# ```

# 

# Run the tests:

# 

# ```powershell

# .\\mvnw.cmd clean test

# ```

# 

# Start the application:

# 

# ```powershell

# .\\mvnw.cmd spring-boot:run

# ```

# 

# The application runs on port `8080`.

# 

# \- Homepage: http://localhost:8080/

# \- Health check: http://localhost:8080/api/health

# 

# The health endpoint returns the application status as JSON.

# 

# \## Building the Docker image

# 

# The Dockerfile uses a multi-stage build. Maven builds the JAR in the first stage, and the second stage runs it using a Java 17 runtime image.

# 

# Build the image:

# 

# ```bash

# docker build -t devops-assessment:1.0 .

# ```

# 

# Run it locally:

# 

# ```bash

# docker run -d --name devops-assessment-test -p 8081:8080 devops-assessment:1.0

# ```

# 

# Check the container:

# 

# ```bash

# docker ps

# ```

# 

# Test the health endpoint:

# 

# ```bash

# curl http://localhost:8081/api/health

# ```

# 

# \### Pushing to Docker Hub

# 

# The application image is published to:

# 

# https://hub.docker.com/r/shashdhar97/devops-assessment

# 

# Log in and push the image:

# 

# ```bash

# docker login -u shashdhar97

# docker tag devops-assessment:1.0 shashdhar97/devops-assessment:1.0

# docker push shashdhar97/devops-assessment:1.0

# ```

# 

# \## CI/CD using GitHub Actions

# 

# The pipeline is available at `.github/workflows/ci-cd.yml`.

# 

# It runs when code is pushed to the configured branches or when a pull request is created against `main`.

# 

# The workflow checks out the code, sets up Java 17, runs Maven tests and, for push events, builds and pushes the Docker image to Docker Hub.

# 

# The image is published with two tags:

# 

# \- `latest`

# \- Git commit SHA

# 

# Docker Hub authentication is handled through GitHub repository secrets. The following secrets need to be configured under \*\*Settings → Secrets and variables → Actions\*\*:

# 

# | Secret | Purpose |

# |---|---|

# | `DOCKERHUB\_USERNAME` | Docker Hub username |

# | `DOCKERHUB\_TOKEN` | Docker Hub access token |

# 

# No credentials are stored in the repository.

# 

# \## Deploying to Kubernetes

# 

# I used Minikube to run the application on a local Kubernetes cluster.

# 

# Start Minikube:

# 

# ```bash

# minikube start --driver=docker --cpus=2 --memory=2200

# ```

# 

# Check that the node is ready:

# 

# ```bash

# kubectl get nodes

# ```

# 

# Apply the Kubernetes manifests:

# 

# ```bash

# kubectl apply -f k8s/

# ```

# 

# The deployment creates two replicas of the application. It also defines readiness and liveness probes against `/api/health`, along with CPU and memory requests and limits.

# 

# The service exposes the application through NodePort `30080`.

# 

# Check the resources:

# 

# ```bash

# kubectl get deployments

# kubectl get pods

# kubectl get svc

# ```

# 

# To access the application locally, run:

# 

# ```bash

# kubectl port-forward svc/devops-assessment-service 8082:8080

# ```

# 

# Then open:

# 

# \- http://localhost:8082/

# \- http://localhost:8082/api/health

# 

# Keep the port-forward command running while accessing the application.

# 

# \## ArgoCD and GitOps

# 

# I used ArgoCD to manage the Kubernetes deployment from the GitHub repository.

# 

# The ArgoCD Application manifest is available in `argocd/application.yaml`. It points to the `main` branch and monitors the `k8s/` directory.

# 

# \### Installing ArgoCD

# 

# Create the namespace:

# 

# ```bash

# kubectl create namespace argocd

# ```

# 

# Install ArgoCD:

# 

# ```bash

# kubectl apply --server-side --force-conflicts -n argocd -f https://raw.githubusercontent.com/argoproj/argo-cd/stable/manifests/install.yaml

# ```

# 

# Check that the pods are running:

# 

# ```bash

# kubectl get pods -n argocd

# ```

# 

# Register the application:

# 

# ```bash

# kubectl apply -f argocd/application.yaml

# ```

# 

# Check its status:

# 

# ```bash

# kubectl get applications -n argocd

# ```

# 

# Once everything is synchronized, the application should show `Synced` and `Healthy`.

# 

# \### Accessing the ArgoCD dashboard

# 

# Run:

# 

# ```bash

# kubectl port-forward svc/argocd-server -n argocd 8080:443

# ```

# 

# Open https://localhost:8080 in your browser.

# 

# The default username is `admin`. The initial password can be retrieved with:

# 

# ```powershell

# kubectl -n argocd get secret argocd-initial-admin-secret -o jsonpath="{.data.password}" | %{ \[System.Text.Encoding]::UTF8.GetString(\[System.Convert]::FromBase64String($\_)) }

# ```

# 

# Change the initial password after logging in.

# 

# The application is configured for automated synchronization, pruning and self-healing. This allows ArgoCD to keep the Kubernetes resources aligned with the manifests in Git.

# 

# \## A few useful commands

# 

# ```bash

# kubectl get pods

# kubectl get deployments

# kubectl get svc

# kubectl logs -l app=devops-assessment

# kubectl get applications -n argocd

# ```

# 

# \## Repository

# 

# \- GitHub: https://github.com/KLAUSANDZIA/devops-assessment

# \- Docker Hub: https://hub.docker.com/r/shashdhar97/devops-assessment

