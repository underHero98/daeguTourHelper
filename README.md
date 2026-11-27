# 대구 여행 도우미

대구에서 갈 만한 곳과 먹을 곳, 머물 숙소를 한 화면에서 찾아보고 여행 후기를 나누는 웹 서비스입니다. 대학 팀 프로젝트 **TourTip**에서 다뤘던 여행 정보 서비스를 바탕으로, 대구에 맞춘 졸업작품을 **개인 프로젝트**로 구현했습니다.

![대구 여행 도우미 메인 화면](docs/home.png)

## 주요 기능

| 기능 | 구현 내용 |
| --- | --- |
| 여행 정보 | 대구의 관광지·숙소·맛집 정보를 조회하고 지도에서 위치를 확인합니다. |
| 로그인 | 카카오·네이버 로그인 응답을 서버에서 처리해 사용자 세션을 연결합니다. |
| 커뮤니티 | 여행 글과 댓글을 작성하고 게시글에 이미지를 첨부할 수 있습니다. |

Java 17 · Spring Boot 3.1.3 · Spring Data JPA · Thymeleaf · MySQL · Gradle

[컨트롤러](src/main/java/com/example/dageutourhelper/controller) · [외부 API 연동](src/main/java/com/example/dageutourhelper/api) · [화면 템플릿](src/main/resources/templates)

## 로컬 실행

1. JDK 17과 MySQL을 준비하고 프로젝트용 데이터베이스와 계정을 생성합니다. 외부 API와 무관하게 소스를 빌드하려면 `./gradlew bootJar testClasses`를 실행합니다.
2. 아래 명령으로 로컬 설정 파일을 복사하고 직접 발급받은 네이버·카카오 앱 정보를 채웁니다. 로그인 콜백은 각각 `/oauth/naver`, `/oauth/kakao`이며 기본 주소는 `http://localhost:8080`입니다.

   ```sh
   cp src/main/resources/Res_keys.properties.example src/main/resources/Res_keys.properties
   ```

3. 셸 환경에 `DB_URL`(MySQL JDBC URL), `DB_USERNAME`, `DB_PASSWORD`를 설정합니다. 관광 데이터 조회에는 공공데이터포털의 디코딩 키 `TOUR_API_KEY`, 지도에는 카카오 JavaScript 키 `KAKAO_MAP_JS_KEY`를 사용합니다. 지도 키는 카카오 개발자 콘솔에서 사용할 웹 도메인을 등록합니다.
4. `./gradlew bootRun`으로 실행한 후 `http://localhost:8080`을 엽니다. 게시글 첨부 파일은 기본적으로 `./uploads/`에 저장하며 `UPLOAD_PATH`로 경로를 지정할 수 있습니다.

저장소에는 소스와 설정 예시가 포함되어 있습니다. 발표 당시의 데이터베이스와 로그인 계정은 포함하지 않습니다.
