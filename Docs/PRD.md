📱 PRD: 시니어 키오스크 마스터 (가제)

1. 프로젝트 개요 (Project Overview)
   프로젝트명: 시니어 키오스크 마스터 (Senior Kiosk Master)

목표: 키오스크 사용에 어려움을 겪는 60대 이상 사용자가 게임을 통해 주문 방법을 익히고, 디지털 기기에 대한 두려움을 없애도록 함.

타겟 사용자: 60대 이상 남녀 (노안, 느린 반응 속도, 복잡한 UI 기피 성향 고려)

플랫폼: Android (추후 iOS 확장 고려하여 Flutter 또는 Native Kotlin 권장)

2. 핵심 기능 요구사항 (Functional Requirements)
   2.1. 게임 플레이 \& 레벨 시스템 (Game Loop)
   레벨 구성: 총 1~50 레벨

난이도 곡선:

Lv 1~10 (입문): 카페 (아메리카노 1잔 주문하기, 테이크아웃 선택)

Lv 11~20 (초급): 패스트푸드 (세트 메뉴 구성, 사이드 변경)

Lv 21~30 (중급): 분식/푸드코트 (여러 메뉴 담기, 결제 수단 선택)

Lv 31~40 (고급): 기차/고속버스 예매 (좌석 선택, 시간 선택)

Lv 41~50 (심화): 관공서 무인민원발급기 및 병원 접수/수납

피드백: 주문 성공 시 화려한 팡파레 효과음과 "성공!" 큰 글씨 노출. 실패 시 "괜찮아요, 다시 해볼까요?" 따뜻한 음성/텍스트 안내.

2.2. 돌발 퀴즈 (Pop-up Quiz)
트리거: 사용자가 \*\*5의 배수 레벨(5, 10, 15...)\*\*을 클리어할 때마다 발생.

콘텐츠: 건강 상식(혈압 관리, 치매 예방 등) 또는 생활 상식.

형식: O/X 퀴즈 또는 2지 선다형 (글씨 매우 크게).

보상: 퀴즈 정답 시 인게임 재화(하트/코인) 지급 또는 칭찬 스탬프.

2.3. 알림 및 데일리 콘텐츠 (Push \& Content)
Push 알림: 매일 정해진 시간(예: 오전 9시)에 알림 발송.

랜딩 페이지: 알림 클릭 시 앱 내 '오늘의 사랑방(가제)' 탭으로 이동.

콘텐츠 내용:

오늘의 명언 / 건강 팁 한 줄.

짧은 영상 (유튜브 API 연동 혹은 서버 내 영상 링크) - 예: "3분 스트레칭".

2.4. 확장성 및 수익화 (Scalability \& Monetization)
광고 영역 (AdPlaceholder):

위치: 화면 최하단 고정 영역 (높이 약 50dp~60dp).

개발 요건: 초기 버전에서는 Visibility: GONE 또는 Invisible로 처리하여 숨김. 추후 AdMob 등의 SDK 연동 시 레이아웃이 깨지지 않도록 미리 공간(Container)을 확보해 둠.

쇼핑 정보 (Future Commerce):

위치: 메인 메뉴 혹은 게임 결과 화면 하단.

설계: "이런 제품 어떠세요?" 형태의 추천 영역을 위한 데이터 구조 미리 설계 (현재는 비활성화).

3. UI/UX 디자인 가이드 (Senior-Friendly Design)
   가독성 (Visibility):

폰트 크기: 기본 텍스트 20sp 이상, 버튼 텍스트 24sp 이상 권장.

명도 대비: 검은 배경에 흰 글씨 혹은 그 반대의 고대비 모드 지원.

터치 인터랙션 (Interaction):

버튼 크기: 최소 48dp x 48dp 이상 (손떨림 고려).

터치 피드백: 버튼 터치 시 즉각적인 소리("띠링")와 진동 피드백 필수.

네비게이션 (Navigation):

'뒤로 가기' 버튼을 물리 버튼에 의존하지 않고, 화면 좌측 상단에 "이전 화면"이라고 크게 명시.

하단 광고 영역과 게임 플레이 영역(터치 영역)을 확실하게 구분하여 오클릭 방지.

4. 기술적 아키텍처 및 개발 전략 (Technical Strategy)
   4.1. 기술 스택 (권장)
   Language: Kotlin (Android Native) 또는 Flutter (크로스플랫폼 용이).

Open Source 활용 전략:

UI Library: 'Material Design Components'를 활용하되 커스텀 스타일 적용.

Dialogs: 'SweetAlert' 류의 오픈소스를 활용하여 퀴즈 팝업 구현.

Image Loading: Glide 또는 Coil.

4.2. 데이터베이스 설계 (Local \& Scalable)
User Table:

current\_level (int): 현재 도달 레벨 (1~50)

is\_ad\_enabled (boolean): 광고 노출 여부 (서버 원격 제어용 Flag)

last\_login\_date (timestamp): 알림 로직용

Quiz Table (Json or Local DB):

quiz\_id, question, answer, explanation

DailyContent Table:

date, quote\_text, video\_url, shopping\_link(추후 사용)

4.3. 화면 구조도 (Wireframe Description)
Plaintext

## \[메인 화면]

## |  \[환경설정]                    \[프로필/레벨] |

|                                              |
|            (오늘의 명언/영상 영역)           |
|                                              |
---

|              \[ 게임 시작하기 ]               |
|            (현재 Level 12 도전!)             |
---

## |         \[ 퀴즈 다시풀기 ] \[ 쇼핑(예정) ]     |

## | (광고 영역 - 현재 숨김 / 높이 확보됨)        |

Plaintext

## \[게임 플레이 화면 - 키오스크 시뮬레이션]

## |  < 이전으로                        \[장바구니]|

|                \[메뉴 이미지]                 |
|             아메리카노 (4,000원)             |
---

|   \[따뜻하게]                   \[시원하게]    |
|  (빨간색 배경)               (파란색 배경)   |
---

## |               \[ 담 기 ]                      |

## | (광고 영역 - 현재 숨김)                      |

5. 개발 단계 (Phases)
   Phase 1 (MVP): 레벨 1~10(카페) 구현, 기본 UI/UX 적용, 로컬 데이터 저장.

Phase 2 (Content): 레벨 50까지 확장, 5레벨 단위 퀴즈 로직 구현, 알림 기능(Local Notification) 구현.

Phase 3 (Monetization Prep): 하단 광고 영역 레이아웃 배치(숨김 처리), 쇼핑 탭 메뉴 공간 확보.

Phase 4 (Release): 구글 플레이 스토어 등록 및 배포.

