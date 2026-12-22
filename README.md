# 🎄 Christmas Café – End-to-End GitOps CI/CD Pipeline

A Christmas-themed café catalogue application built using **Java, Spring Boot, Thymeleaf, HTML and CSS**, with an automated CI/CD and GitOps deployment workflow using **Jenkins, Docker, Kubernetes, Helm and Argo CD**.

This project demonstrates how application code can be automatically built, containerized, published and deployed to Kubernetes using a GitOps approach.

---

## 📌 Project Overview

Christmas Café is a static-style catalogue website featuring Christmas cakes, drinks, decorations and festive specials.

The main objective of this project is to implement an end-to-end DevOps workflow:

- Automate application builds using Jenkins and Maven.
- Build and publish Docker images to Docker Hub.
- Automatically update the Docker image tag in a separate Helm Git repository.
- Use Argo CD to detect Git changes and synchronize the application to Kubernetes.
- Maintain the desired Kubernetes state through GitOps.

**Important:** The application does not use a database, shopping cart, online ordering or payment functionality.

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java 21 | Application development |
| Spring Boot | Backend application framework |
| Thymeleaf | Server-side HTML rendering |
| HTML / CSS | User interface |
| Maven | Application build |
| Jenkins(Multibranch Pipeline) | CI/CD pipeline automation |
| Jenkins Agent | Custom Docker Build Agent - Linux (Ubuntu WSL2) [Custom Jenkins Agent Image: prabhu2829/maven-docker-agent:v1 (Docker Hub)]|
| Docker(Multi-Stage Builds) | Application containerization |
| Docker Hub | Container image registry |
| Kubernetes (Kind) | Container orchestration |
| Helm | Kubernetes application packaging |
| Argo CD | GitOps continuous delivery |
| GitHub | Source code and configuration management |

## 🏗️ Architecture

```text

GitHub App Repository (christmas-cafe)
       │
       ▼ (Pipeline Trigger)
Jenkins Pipeline (Custom Maven + Docker CLI Agent)
       │
       ├──► 1. Checkout & Maven Build (Java 21)
       ├──► 2. Multi-Stage Docker Build & Push to Docker Hub
       ├──► 3. Update Image Tag in Helm Repo (values.yaml)
       └──► 4. Post-Build Image & Workspace Cleanup
       │
       ▼ (Git Commit to christmas-cafe-helm)
Argo CD (Continuous Sync)
       │
       ▼
Kubernetes Cluster (Zero-Downtime Rollout)

```

**GitOps principle:** Jenkins is responsible for building and publishing the image and updating the Helm repository. Argo CD is responsible for deployment and synchronization with Kubernetes.

---

## 📂 GitHub Repositories

### 1. Application Repository

[Christmas Café Application](https://github.com/Prabhu2802/christmas-cafe)

Contains:
- Spring Boot application source code.
- Thymeleaf templates and static resources.
- Dockerfile.
- Jenkinsfile.
- Maven configuration.
- Project documentation.

### 2. Helm Repository

[Christmas Café Helm Chart](https://github.com/Prabhu2802/christmas-cafe-helm)

Contains:
- `Chart.yaml`
- `values.yaml`
- `templates/`
- Kubernetes deployment and service templates.

The Helm chart is maintained separately from the application source code.

---

## ☕ Application Details

The application is developed using Spring Boot and Thymeleaf.

### Features

- Christmas Café home page.
- Cakes catalogue.
- Drinks catalogue.
- Christmas decorations catalogue.
- Christmas specials.
- Contact page.
- Responsive Christmas-themed user interface.
- Local static image assets.

<img width="1919" height="968" alt="Screenshot 2026-12-18 190911" src="https://github.com/user-attachments/assets/ec8b8555-f0a4-4246-a469-3338837d9cf5" />


*Christmas Café home page.*

---

## 🐳 Docker Implementation

The application is containerized using a multi-stage Docker build.

The Maven build is performed inside the Docker builder stage rather than as a separate Maven build step in Jenkins.

### Docker Image

Docker Hub repository:

[prabhu2829/christmas-cafe](https://hub.docker.com/r/prabhu2829/christmas-cafe)

### Build Docker Image Locally

```bash
docker build -t christmas-cafe:1.0 .
```

### Run the Container

```bash
docker run --rm -p 8085:8085 christmas-cafe:1.0
```

Access the application:

```text
http://localhost:8085
```

---

## ⚙️ Jenkins CI/CD Pipeline

Jenkins automates the application build, Docker image publishing and Helm configuration update.

### Pipeline Stages

| Stage | Description |
|---|---|
| Checkout SCM | Checks out application source code from GitHub |
| Init | Initializes pipeline variables and build information |
| Docker Build & Push | Builds the Docker image and pushes it to Docker Hub |
| Update values.yaml File | Updates the image tag in the separate Helm repository |
| Post Actions | Executes post-build actions and reports the result |


### Custom Jenkins Agent Image

To keep the Jenkins controller lightweight and isolate build dependencies, a custom Docker agent image (prabhu2829/maven-docker-agent:v1) was built on top of Maven 3.9.9 (Eclipse Temurin JDK 17) with the standalone Docker CLI pre-installed.

• Isolated Ephemeral Builds: Jenkins spins up a fresh container from this image for every pipeline execution and destroys it once the build completes.

• Docker-out-of-Docker (DooD): The host Docker socket (/var/run/docker.sock) is mounted directly into the agent container, allowing Jenkins to build and push container images using the host's Docker daemon without the overhead of Docker-in-Docker (DinD).

### Jenkins Pipeline

In the below screenshot, I have updated the price of Red Velvet Cake to Rs.550 and ran the Jenkins Pipeline.

<img width="1890" height="907" alt="Screenshot 2026-12-18 182336" src="https://github.com/user-attachments/assets/8a6433ae-5077-49f9-82c3-f70c81d369ad" />

<img width="1919" height="648" alt="Screenshot 2026-12-18 183225" src="https://github.com/user-attachments/assets/4e99b63e-fc05-4be3-9383-305bd8166940" />

*Successful Jenkins pipeline execution – Build #47.*

### Automated Image Tag Update

After publishing the Docker image, Jenkins updates the Helm repository's `values.yaml`.

The image tag is updated using the Jenkins build number.

This ensures that the Helm configuration references the image version produced by the corresponding Jenkins build.

### Helm Repository Update Screenshot

<img width="1919" height="996" alt="Screenshot 2026-12-18 183344" src="https://github.com/user-attachments/assets/c83337ad-2442-4ded-8ff9-ca8667e924ed" />


*Jenkins successfully updated the image tag to 47 in the separate Helm repository.*

---

### Docker Hub Published Image

<img width="1898" height="812" alt="Screenshot 2026-12-18 183539" src="https://github.com/user-attachments/assets/1b61d4f7-cbd3-456a-83bf-af21d06313eb" />


## ⛵ Helm Configuration

Helm is used to package and manage the Kubernetes application configuration.

The Helm chart is maintained in a separate GitHub repository:

[Christmas Café Helm Repository](https://github.com/Prabhu2802/christmas-cafe-helm)

### Important Configuration

The `values.yaml` file contains the Docker image repository, pull policy and image tag.

```yaml
image:
  repository: prabhu2829/christmas-cafe
  pullPolicy: Always
  tag: "47"
```

Jenkins automatically updates the image tag whenever a new image is successfully published.

The Helm chart contains Kubernetes resource templates.

---

## 🔄 Argo CD – GitOps Continuous Delivery

Argo CD is used to implement GitOps-based deployment.

It monitors the Helm GitHub repository and synchronizes the Kubernetes cluster with the desired configuration stored in Git.

### Argo CD Application Configuration

| Configuration | Value |
|---|---|
| Application Name | christmas-cafe |
| Source Repository | `https://github.com/Prabhu2802/christmas-cafe-helm.git` |
| Target Revision | `main` |
| Chart Path | `.` |
| Destination Cluster | `https://kubernetes.default.svc` |
| Destination Namespace | `christmas-cafe` |
| Sync Policy | Automatic |

### Automated Synchronization

The Argo CD application is configured for automated synchronization.

- **Auto-Sync:** Automatically applies Git changes to Kubernetes.
- **Prune:** Removes resources that are no longer defined in Git.
- **Self-Heal:** Reconciles manual changes in Kubernetes with the desired Git configuration.

### Argo CD Screenshot

<img width="1909" height="996" alt="Screenshot 2026-12-18 183810" src="https://github.com/user-attachments/assets/9390b5b1-cfe1-4225-840c-ac1418d4be06" />

*Argo CD synchronization and application health.*

---

## ☸️ Kubernetes Deployment

The application is deployed to a local Kubernetes cluster(Kind).

Kubernetes manages the application containers using the resources defined in the Helm chart.

### Verify Kubernetes Deployment

Check running pods:

```bash
kubectl get pods -n christmas-cafe
```

Check deployments:

```bash
kubectl get deployments -n christmas-cafe
```

### Kubernetes Screenshot

<img width="478" height="64" alt="Screenshot 2026-12-18 184033" src="https://github.com/user-attachments/assets/2eb39a42-2170-490c-9beb-62e77a520e1a" />

*Christmas Café pod running in Kubernetes.*

---

### Live Application Running on Kubernetes

<img width="1919" height="989" alt="Screenshot 2026-12-18 190944" src="https://github.com/user-attachments/assets/4965b43e-81da-4724-a8c3-aabaa7ab3e4b" />

In the above screenshot, You can see the price of Red Velvet Cake is updated to Rs.550/-


## 🚀 How to Reproduce the Project

### Prerequisites

Install and configure:

- JDK 21
- Maven
- Git
- Docker Desktop
- Jenkins
- Kind
- kubectl
- Helm
- Argo CD

### Step 1 – Clone the Application Repository

```bash
git clone https://github.com/Prabhu2802/christmas-cafe.git
cd christmas-cafe
```

### Step 2 – Run the Application Locally

```bash
mvn spring-boot:run
```

Open:

```text
http://localhost:8085
```

### Step 3 – Build the Docker Image

```bash
docker build -t prabhu2829/christmas-cafe:1 .
```

### Step 4 – Configure Jenkins

- Configure the application GitHub repository in Jenkins.
- Configure Docker Hub credentials in Jenkins.
- Configure the GitHub token credential for the Helm repository.
- Execute the Jenkins pipeline.

### Step 5 – Configure Argo CD

- Install Argo CD in the Kind cluster.
- Connect the Helm GitHub repository.
- Create an Argo CD application.
- Configure the chart path as `.`.
- Set the destination namespace to `christmas-cafe`.
- Enable automatic sync, prune and self-heal.

### Step 6 – Verify Deployment

Check the Argo CD application status and Kubernetes resources.

```bash
kubectl get pods -n christmas-cafe
kubectl get deployment -n christmas-cafe
```

---

## 🔐 Security Considerations

- Store Docker Hub credentials in Jenkins Credentials.
- Store GitHub Personal Access Tokens as Jenkins Secret Text credentials.
- Do not commit credentials, tokens or passwords to GitHub.
- Grant GitHub tokens only the repository permissions required for the pipeline.

---

## 🎯 Project Outcomes

Through this project, the following DevOps practices were implemented:

- Automated CI/CD pipeline using Jenkins.
- Multi-stage Docker image build.
- Automated Docker image publishing.
- Automated image tag updates in a separate Git repository.
- Helm-based Kubernetes configuration management.
- GitOps deployment using Argo CD.
- Kubernetes deployment using Kind.
- Automated synchronization, pruning and self-healing.

**Final Outcome:** Implemented an end-to-end CI/CD and GitOps workflow in which triggering the Jenkins pipeline automatically builds the application, publishes a versioned Docker image, updates the Helm configuration repository, and rolls out the updated deployment to Kubernetes via Argo CD.

---

## 👨‍💻 Author

**Solomon Prabhu**

GitHub: [Prabhu2802](https://github.com/Prabhu2802)

**Project:** Christmas Café – CI/CD and GitOps Implementation
