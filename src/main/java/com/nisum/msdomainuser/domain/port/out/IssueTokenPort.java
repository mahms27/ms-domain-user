
package com.nisum.msdomainuser.domain.port.out;

import com.nisum.msdomainuser.domain.model.User;

public interface IssueTokenPort {
    String issueFor(User user);
}
