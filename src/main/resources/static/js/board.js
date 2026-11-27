$(document).ready(function () {

    commentSave();
    commentCss();
    commentFocus();
    commentHide();
    clickHeart();
    checkHeart();

    //전체 글 보기
    $(".allBoard").on("click", function () {
        window.location.href = "/board";
    });

    //내가 쓴 글
    $(".myWriteBoard").on("click", function () {
        $.ajax({
            type: "get",
            url: "/myBoards",
            success: function (boardList) {
                $("#boardListContainer").replaceWith(boardList);
                commentSave();
                commentCss();
                commentFocus();
                commentHide();
                checkHeart();
                clickHeart();
            }
        });

    });

    //좋아요 누른 글
    $(".myLikeBoard").on("click", function () {
        $.ajax({
            type: "get",
            url: "/myLikeBoards",
            success: function (boardList) {
                $("#boardListContainer").replaceWith(boardList);
                commentSave();
                commentCss();
                commentFocus();
                commentHide();
                checkHeart();
                clickHeart();
            }
        });

    });

});


// 댓글 3개 이상일때 숨기기 + 댓글 더보기/숨기기 버튼 start
function commentHide() {
    let commentRegi = document.querySelectorAll(".commentRegiBox");
    for (i = 0; i < commentRegi.length; i++) {
        if ($(commentRegi.item(i)).next().children().length > 3) {
            $(commentRegi.item(i)).next().next().css('display', 'inline-block');
            for (j = 3; j < $(commentRegi.item(i)).next().children().length; j++) {
                $(commentRegi.item(i)).next().children().eq(j).css({
                    "display": "none"
                })
            }

            $(commentRegi.item(i)).next().next().on("click", function () {
                if ($(this).text() == "댓글 더 보기") {
                    $(this).prev().find(".commentView").css('display', 'block');
                    $(this).text("댓글 숨기기");
                } else {
                    for (l = 3; l < $(this).prev().children().length; l++) {
                        $(this).prev().children().eq(l).css({
                            "display": "none"
                        })
                    }
                    $(this).text("댓글 더 보기");
                }
            });
        }
    }
}

// 댓글 input창 선택시 취소 댓글 보이기
function commentFocus() {
    let commentInput = document.querySelectorAll(".commentInput");
    $(commentInput).focus(function () {
        $(this).parent().next().css({
            "display": "flex"
        });
    });
}


// 댓글 input에 변경 감지시 댓글 색 변경
function commentCss() {
    $(".commentInput").on("propertychange change keyup paste input", function () {
        $(this).parent().next().children().eq(1).attr('style', 'background-color: rgb(255, 196, 81) !important');
    });
}

// 댓글 저장 start
function commentSave() {
    $(".commentBtn").on("click", function () {

        let boardId = $(this).val();
        let content = $(this).parent().prev().children().eq(1).val();
        var comment = {"boardId": boardId, "content": content}

        $.ajax({
            type: "post",
            url: "/comment",
            contentType: "application/json",
            data: JSON.stringify(comment),
            success: function (result) {
                if (result == 0) {
                    alert("로그인 하세요");
                } else if (result == 9) {
                    alert("write comment!!!");
                    window.location.href = "/board";
                }

            },
            error: function () {
                console.log("comment ajax error!");
            }
        })
    });

}

// 좋아요 클릭
function clickHeart() {

    $(".boardHeart").on("click", function () {

        let boardId = $(this).val();
        // console.log(boardId);
        var board = {"boardId": boardId}

        let className = $(this).children().attr("class");
        let heart = $(this).children().eq(0);
        // let likeCnt = $(this).parent().next();

        $.ajax({
            type: "post",
            url: "/heart",
            contentType: "application/json",
            data: JSON.stringify(board),
            success: function (result) {
                if (result == 0) {
                    alert("로그인이 필요한 서비스입니다.");
                }
                let heartFill = "<svg xmlns=\"http://www.w3.org/2000/svg\" width=\"16\" height=\"16\" fill=\"red\" class=\"bi bi-heart-fill\" viewBox=\"0 0 16 16\">"
                    + "<path fill-rule=\"evenodd\" d=\"M8 1.314C12.438-3.248 23.534 4.735 8 15-7.534 4.736 3.562-3.248 8 1.314z\"/>"
                    + "</svg>";
                let heartBlank = "<svg xmlns=\"http://www.w3.org/2000/svg\" width=\"16\" height=\"16\" fill=\"red\" class=\"bi bi-heart\" viewBox=\"0 0 16 16\">"
                    + "<path d=\"m8 2.748-.717-.737C5.6.281 2.514.878 1.4 3.053c-.523 1.023-.641 2.5.314 4.385.92 1.815 2.834 3.989 6.286 6.357 3.452-2.368 5.365-4.542 6.286-6.357.955-1.886.838-3.362.314-4.385C13.486.878 10.4.28 8.717 2.01L8 2.748zM8 15C-7.333 4.868 3.279-3.04 7.824 1.143c.06.055.119.112.176.171a3.12 3.12 0 0 1 .176-.17C12.72-3.042 23.333 4.867 8 15z\"/>"
                    + "</svg>";

                if (className == "bi bi-heart") {
                    heart.replaceWith(heartFill);
                }
                if (className == "bi bi-heart-fill") {
                    heart.replaceWith(heartBlank);
                }
                reload();

            },
            error: function () {
                alert("로그인이 필요한 서비스입니다.");
            }

        })

    });

}

// 로그인한 유저가 좋아요 누른 게시글 확인
function checkHeart() {
    $.ajax({
        type: "get",
        url: "/checkHeart",
        dataType: "json",
        success: function (hearts) {
            $(hearts).each(function () {
                let heartBtnBox = document.querySelectorAll(".heartBtnBox");
                let heartFill = "<svg xmlns=\"http://www.w3.org/2000/svg\" width=\"16\" height=\"16\" fill=\"red\" class=\"bi bi-heart-fill\" viewBox=\"0 0 16 16\">"
                    + "<path fill-rule=\"evenodd\" d=\"M8 1.314C12.438-3.248 23.534 4.735 8 15-7.534 4.736 3.562-3.248 8 1.314z\"/>"
                    + "</svg>";

                heartBtnBox.forEach(e => {
                    if ($(e).attr("value") == this) {
                        $(e).children().eq(0).remove();
                        $(e).children().eq(0).append(heartFill);
                        return false;
                    }


                });

            });
        }
    });
}

function reload() {
    $.ajax({
        type: "get",
        url: "/reloadList",
        success: function (boardList) {
            $("#boardListContainer").replaceWith(boardList);
            commentCss();
            commentFocus();
            commentHide();
            checkHeart();
        }
    })
}