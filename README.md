# Christmas Café Catalogue

A static-style Christmas café catalogue built with Spring Boot, Thymeleaf, HTML and CSS.

## Features
- Home page with Christmas café hero section
- Cakes, drinks, decorations and Christmas specials categories
- Featured product catalogue with sample prices
- Contact/footer information
- Local image assets under `src/main/resources/static/images`
- No database, shopping cart, online ordering, payment or customer accounts

## Requirements
- JDK 17
- Maven 3.6.3 or newer
- Docker (optional, for container build)

## Run locally
```bash
mvn spring-boot:run
```
Open http://localhost:8085

## Build a JAR
```bash
mvn clean package
java -jar target/christmas-cafe-1.0.0.jar
```

## Build and run with Docker
The Dockerfile uses a multi-stage build. Maven packages the application inside the builder stage.
```bash
docker build -t christmas-cafe:1.0 .
docker run --rm -p 8085:8085 christmas-cafe:1.0
```

## CAPA / GitOps practice flow
Developer -> Git -> Jenkins -> Docker image build and push -> GitOps Helm values update -> Argo CD -> Kubernetes.

Jenkins builds and pushes the container image, then commits the new image tag to the GitOps repository. Argo CD watches the GitOps repository and deploys the Helm chart. Jenkins should not run `kubectl apply` or `helm install` in this GitOps flow.


### Image sizing correction
The hero now uses a wide banner cropped from the approved reference image to preserve the cup and decorations at their intended scale. Catalogue images use `object-fit: contain` to avoid tight, unexpected crops.


### Hero duplicate-text correction
The supplied hero banner image already contains the welcome heading and descriptive copy. The duplicate HTML overlay has been removed so the hero text is displayed only once. The desktop banner is enlarged slightly (104%) to bring the image composition closer to the approved preview.


### Preview alignment update
Desktop category and featured image cards now use the same photographic `cover` crop style as the approved preview. Responsive grid safeguards keep the four-column category and five-column featured layout on desktop, then reflow to two/three columns on tablet and two columns on small mobile screens without horizontal clipping.


### Multi-page navigation
The top navigation and home-page category cards now open dedicated routes: `/cakes`, `/drinks`, `/decorations`, `/specials`, and `/contact`. Category routes render their own collection page using Thymeleaf and the existing local image assets. Run with `mvn spring-boot:run` and visit each route directly or click the navigation.


### Expanded menu and contact page
- Cakes: Plum Cake, Chocolate Cake, Christmas Fruit Cake and Red Velvet Cake.
- Drinks: Hot Chocolate, Peppermint Mocha, Spiced Apple Cider and Cinnamon Latte.
- Decorations: Christmas Star, Serial Bulbs, Greeting Cards, tree decorations, ornaments, wreath and tabletop tree.
- Specials: Gingerbread Cookies, Fruit Cake, Holiday Cookie Box, Chocolate Yule Log, Hot Chocolate Treat and Festive Gift Hamper.
- Contact: phone/email display, name/email/phone fields and a message textarea. Replace the clearly marked sample phone/email values with the café's real contact details. The form is currently front-end only; a backend handler is needed to receive messages.


### Item-specific images and demo contact details
Updated the collection data so each item points to a relevant, distinct image asset instead of recycling unrelated category photos. Added a dedicated Christmas greeting-card visual and separate festive crops for cake, mocha, star and gift-hamper items. The contact page now displays the clearly labelled demo phone number **+91 98765 43210** and demo email **hello@christmascafe.example**. Replace these before publishing.
