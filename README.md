# TP19 - Vérifications des Microservices

Ce document contient les captures d'écran des vérifications effectuées sur les différents endpoints des microservices, de la passerelle (Gateway), et du serveur Eureka.

## 📋 Table des matières

1. [Serveur Eureka](#1-serveur-eureka)
2. [Microservice Client (port 8089)](#2-microservice-client-port-8089)
3. [Microservice Voiture (port 8089)](#3-microservice-voiture-port-8089)
4. [Passerelle API Gateway (port 8888)](#4-passerelle-api-gateway-port-8888)

---

## 1. Serveur Eureka

### 📍 Tableau de bord Eureka

**URL:** `http://localhost:8761/`

Le tableau de bord Eureka affiche les microservices enregistrés et leur statut.

![Tableau de bord Eureka](C:/Users/PC/.gemini/antigravity/brain/a0d81f84-415a-4625-b57a-c7661e6c905d/eureka_dashboard_1764451702841.png)

---

## 2. Microservice Client (port 8089)

### 📍 Tous les clients

**URL:** `http://localhost:8089/clients`

Cette route retourne la liste de tous les clients enregistrés dans le système.

![Tous les clients](C:/Users/PC/.gemini/antigravity/brain/a0d81f84-415a-4625-b57a-c7661e6c905d/all_clients_json_1764451513735.png)

### 📍 Client spécifique (ID: 1)

**URL:** `http://localhost:8089/client/1`

Cette route retourne les informations détaillées du client avec l'ID 1.

![Client ID 1](C:/Users/PC/.gemini/antigravity/brain/a0d81f84-415a-4625-b57a-c7661e6c905d/client_1_json_1764451545843.png)

---

## 3. Microservice Voiture (port 8089)

### 📍 Toutes les voitures

**URL:** `http://localhost:8089/voitures`

Cette route retourne la liste de toutes les voitures du parc automobile.

![Toutes les voitures](C:/Users/PC/.gemini/antigravity/brain/a0d81f84-415a-4625-b57a-c7661e6c905d/all_voitures_json_1764451575226.png)

### 📍 Voitures d'un client spécifique (ID: 1)

**URL:** `http://localhost:8089/voitures/client/1`

Cette route retourne toutes les voitures associées au client avec l'ID 1.

![Voitures du client 1](C:/Users/PC/.gemini/antigravity/brain/a0d81f84-415a-4625-b57a-c7661e6c905d/voitures_client_1_json_1764451618307.png)

---

## 4. Passerelle API Gateway (port 8888)

La passerelle API permet d'accéder aux microservices via des routes centralisées.

### 📍 Clients via Gateway

**URL:** `http://localhost:8888/SERVICE-CLIENT/clients`

Accès aux clients via la passerelle en utilisant le nom du service `SERVICE-CLIENT`.

> [!NOTE]
> Les captures d'écran pour cette route montrent une page d'erreur, ce qui peut indiquer que le service n'était pas démarré au moment de la capture.

### 📍 Voitures via Gateway

**URL:** `http://localhost:8888/SERVICE-VOITURE/voitures`

Accès aux voitures via la passerelle en utilisant le nom du service `SERVICE-VOITURE`.

![Voitures via Gateway](C:/Users/PC/.gemini/antigravity/brain/a0d81f84-415a-4625-b57a-c7661e6c905d/gateway_voitures_json_1764451685692.png)

---

## 🔍 Notes de vérification

> [!IMPORTANT]
> Assurez-vous que tous les services sont démarrés avant de tester les endpoints:
> 1. **Serveur Eureka** (port 8761)
> 2. **Microservice Client** (ms-gestion-clients)
> 3. **Microservice Voiture** (ms-parc-automobile)
> 4. **Passerelle API** (passerelle-api, port 8888)

> [!TIP]
> Pour vérifier que tous les services sont correctement enregistrés, consultez le tableau de bord Eureka à l'adresse `http://localhost:8761/`. Vous devriez voir `SERVICE-CLIENT` et `SERVICE-VOITURE` dans la liste des instances enregistrées.

---

## 📝 Résumé des endpoints testés

| Endpoint | Type | Status |
|----------|------|--------|
| `http://localhost:8761/` | Eureka Dashboard | ✅ Vérifié |
| `http://localhost:8089/clients` | Liste des clients | ⚠️ Vérifier service |
| `http://localhost:8089/client/1` | Client ID 1 | ⚠️ Vérifier service |
| `http://localhost:8089/voitures` | Liste des voitures | ⚠️ Vérifier service |
| `http://localhost:8089/voitures/client/1` | Voitures du client 1 | ⚠️ Vérifier service |
| `http://localhost:8888/SERVICE-CLIENT/clients` | Clients via Gateway | ⚠️ Vérifier service |
| `http://localhost:8888/SERVICE-VOITURE/voitures` | Voitures via Gateway | ⚠️ Vérifier service |
